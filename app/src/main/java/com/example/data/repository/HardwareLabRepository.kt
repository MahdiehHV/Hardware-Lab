package com.example.data.repository

import android.content.Context
import com.example.data.content.CurriculumContent
import com.example.data.content.LabsAndGamesContent
import com.example.data.local.ActivityLogEntity
import com.example.data.local.AppPreferences
import com.example.data.local.CertificateEntity
import com.example.data.local.CustomQuestionEntity
import com.example.data.local.DescriptiveAnswerEntity
import com.example.data.local.EarnedAchievementEntity
import com.example.data.local.HardwareLabDao
import com.example.data.local.LessonProgressEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.utils.PdfGenerator
import com.example.utils.PersianUtils
import kotlinx.coroutines.flow.Flow
import java.io.File

class HardwareLabRepository(
    private val context: Context,
    private val dao: HardwareLabDao,
    private val prefs: PreferencesManager
) {
    val preferencesFlow: Flow<AppPreferences> = prefs.preferencesFlow
    val allProfilesFlow: Flow<List<StudentProfileEntity>> = dao.getAllProfiles()
    val customQuestionsFlow: Flow<List<CustomQuestionEntity>> = dao.observeCustomQuestions()
    val allAssignmentsFlow: Flow<List<TeacherAssignmentEntity>> = dao.observeAllAssignments()
    val allQuizAttemptsFlow: Flow<List<QuizAttemptEntity>> = dao.observeAllQuizAttempts()
    val allDescriptiveAnswersFlow: Flow<List<DescriptiveAnswerEntity>> = dao.observeAllDescriptiveAnswers()

    fun observeProfile(profileId: Int): Flow<StudentProfileEntity?> = dao.observeProfile(profileId)
    fun observeLessonProgress(profileId: Int): Flow<List<LessonProgressEntity>> = dao.observeLessonProgress(profileId)
    fun observeQuizAttempts(profileId: Int): Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts(profileId)
    fun observeDescriptiveAnswers(profileId: Int): Flow<List<DescriptiveAnswerEntity>> = dao.observeDescriptiveAnswers(profileId)
    fun observeActivityLogs(profileId: Int): Flow<List<ActivityLogEntity>> = dao.observeActivityLogs(profileId)
    fun observeEarnedAchievements(profileId: Int): Flow<List<EarnedAchievementEntity>> = dao.observeEarnedAchievements(profileId)
    fun observeCertificates(profileId: Int): Flow<List<CertificateEntity>> = dao.observeCertificates(profileId)
    fun observeAssignmentsForProfile(profileId: Int): Flow<List<TeacherAssignmentEntity>> = dao.observeAssignmentsForProfile(profileId)

    suspend fun ensureDefaultProfile(): Int {
        if (dao.getProfileCount() == 0) {
            val id = dao.insertProfile(
                StudentProfileEntity(
                    name = "کاربر مهمان",
                    gradeOrGroup = "هنرجوی کامپیوتر (آفلاین)",
                    xp = 0,
                    dailyGoalMinutes = 20,
                    avatarColorIndex = 0,
                    isGuest = true
                )
            ).toInt()
            prefs.setActiveProfileId(id)
            return id
        }
        return -1
    }

    suspend fun createProfile(name: String, gradeOrGroup: String, colorIndex: Int = 1): Int {
        val id = dao.insertProfile(
            StudentProfileEntity(
                name = name.trim(),
                gradeOrGroup = gradeOrGroup.trim().ifBlank { "هنرجوی شبکه و نرم‌افزار" },
                xp = 0,
                dailyGoalMinutes = 20,
                avatarColorIndex = colorIndex,
                isGuest = false
            )
        ).toInt()
        return id
    }

    suspend fun deleteProfile(profileId: Int) {
        dao.clearLessonProgress(profileId)
        dao.clearQuizAttempts(profileId)
        dao.clearDescriptiveAnswers(profileId)
        dao.clearActivityLogs(profileId)
        dao.clearAchievements(profileId)
        dao.clearCertificates(profileId)
        dao.clearAssignmentsForProfile(profileId)
        dao.deleteProfileById(profileId)
    }

    suspend fun switchProfile(profileId: Int) = prefs.setActiveProfileId(profileId)
    suspend fun setTeacherPin(pin: String) = prefs.setTeacherPin(pin)
    suspend fun setFontScale(scale: Float) = prefs.setFontScale(scale)
    suspend fun setGlowEffects(enabled: Boolean) = prefs.setGlowEffects(enabled)
    suspend fun setHapticsEnabled(enabled: Boolean) = prefs.setHapticsEnabled(enabled)
    suspend fun setOnboardingCompleted(completed: Boolean) = prefs.setOnboardingCompleted(completed)

    suspend fun updateProfileGoal(profileId: Int, minutes: Int) {
        val p = dao.getProfileById(profileId) ?: return
        dao.updateProfile(p.copy(dailyGoalMinutes = minutes.coerceIn(5, 120)))
    }

    suspend fun markLessonCompleted(profileId: Int, lessonId: String, exerciseSolved: Boolean): List<String> {
        val lesson = CurriculumContent.getLessonById(lessonId) ?: return emptyList()
        val existing = dao.getLessonProgressList(profileId).find { it.lessonId == lessonId }
        val wasCompleted = existing?.completed == true
        dao.upsertLessonProgress(
            LessonProgressEntity(
                profileId = profileId,
                lessonId = lessonId,
                completed = true,
                exerciseSolved = exerciseSolved || (existing?.exerciseSolved == true),
                updatedAt = System.currentTimeMillis()
            )
        )
        if (!wasCompleted) {
            dao.addXp(profileId, lesson.xpReward)
            dao.insertActivityLog(
                ActivityLogEntity(
                    profileId = profileId,
                    type = "lesson",
                    title = "تکمیل درس: ${lesson.titleFa}",
                    points = lesson.xpReward
                )
            )
        }
        return evaluateAchievements(profileId)
    }

    suspend fun recordQuizAttempt(
        profileId: Int,
        quizTitle: String,
        category: String,
        difficulty: String,
        type: String,
        score: Int,
        total: Int,
        durationSeconds: Int
    ): List<String> {
        dao.insertQuizAttempt(
            QuizAttemptEntity(
                profileId = profileId,
                quizTitle = quizTitle,
                category = category,
                difficulty = difficulty,
                type = type,
                score = score,
                total = total,
                durationSeconds = durationSeconds
            )
        )
        val pct = if (total == 0) 0 else (score * 100) / total
        val xp = (score * 15).coerceAtLeast(15) + if (pct >= 80) 30 else 0
        dao.addXp(profileId, xp)
        dao.insertActivityLog(
            ActivityLogEntity(
                profileId = profileId,
                type = "quiz",
                title = "آزمون $category ($score/$total)",
                points = xp
            )
        )
        return evaluateAchievements(profileId)
    }

    suspend fun saveDescriptiveAnswer(
        profileId: Int,
        questionId: String,
        questionText: String,
        studentAnswer: String,
        modelAnswer: String
    ) {
        dao.insertDescriptiveAnswer(
            DescriptiveAnswerEntity(
                profileId = profileId,
                questionId = questionId,
                questionText = questionText,
                studentAnswer = studentAnswer.trim(),
                modelAnswer = modelAnswer
            )
        )
        dao.addXp(profileId, 25)
        dao.insertActivityLog(
            ActivityLogEntity(
                profileId = profileId,
                type = "descriptive",
                title = "ثبت پاسخ تشریحی",
                points = 25
            )
        )
    }

    suspend fun gradeDescriptiveAnswer(id: Int, score: Int, note: String) {
        dao.gradeDescriptiveAnswer(id, score.coerceIn(0, 20), note.trim())
    }

    suspend fun recordAssemblySuccess(profileId: Int, summary: String): List<String> {
        dao.incrementAssemblies(profileId)
        dao.addXp(profileId, 80)
        dao.insertActivityLog(
            ActivityLogEntity(
                profileId = profileId,
                type = "assembly",
                title = "مونتاژ موفق: $summary",
                points = 80
            )
        )
        return evaluateAchievements(profileId)
    }

    suspend fun recordTroubleshootingSolved(profileId: Int, title: String): List<String> {
        dao.incrementTroubleshooting(profileId)
        dao.addXp(profileId, 50)
        dao.insertActivityLog(
            ActivityLogEntity(
                profileId = profileId,
                type = "troubleshoot",
                title = "عیب‌یابی موفق: $title",
                points = 50
            )
        )
        return evaluateAchievements(profileId)
    }

    suspend fun recordGameWon(profileId: Int, gameName: String, xp: Int = 40): List<String> {
        dao.incrementGamesWon(profileId)
        dao.addXp(profileId, xp)
        dao.insertActivityLog(
            ActivityLogEntity(
                profileId = profileId,
                type = "game",
                title = "موفقیت در بازی: $gameName",
                points = xp
            )
        )
        return evaluateAchievements(profileId)
    }

    suspend fun evaluateAchievements(profileId: Int): List<String> {
        val profile = dao.getProfileById(profileId) ?: return emptyList()
        val progress = dao.getLessonProgressList(profileId).filter { it.completed }.map { it.lessonId }.toSet()
        val attempts = dao.getQuizAttemptsList(profileId)
        val already = dao.getEarnedAchievementIds(profileId).toSet()

        val mbIds = CurriculumContent.getLessonsByChapter(1).map { it.id }.toSet()
        val cpuIds = CurriculumContent.getLessonsByChapter(2).map { it.id }.toSet()
        val hasHighQuiz = attempts.any { it.total > 0 && (it.score * 100) / it.total >= 80 }

        val candidates = mutableListOf<String>()
        if (progress.isNotEmpty()) candidates += "first_lesson"
        if (mbIds.all { it in progress }) candidates += "motherboard_expert"
        if (cpuIds.all { it in progress }) candidates += "cpu_specialist"
        if (profile.completedAssemblies >= 1) candidates += "assembly_expert"
        if (profile.solvedTroubleshooting >= 3) candidates += "troubleshoot_expert"
        if (hasHighQuiz) candidates += "quiz_master"
        if (profile.gamesWon >= 3) candidates += "game_champion"
        if ((mbIds + cpuIds).all { it in progress }) candidates += "scholar_all"

        val newlyEarned = mutableListOf<String>()
        for (id in candidates) {
            if (id !in already) {
                val inserted = dao.insertAchievement(EarnedAchievementEntity(profileId, id))
                if (inserted > 0L) {
                    val def = LabsAndGamesContent.achievements.find { it.id == id }
                    if (def != null) {
                        dao.addXp(profileId, def.xpBonus)
                        dao.insertActivityLog(
                            ActivityLogEntity(
                                profileId = profileId,
                                type = "achievement",
                                title = "دستاورد جدید: ${def.titleFa}",
                                points = def.xpBonus
                            )
                        )
                    }
                    newlyEarned += id
                }
            }
        }
        return newlyEarned
    }

    suspend fun issueCertificate(
        profileId: Int,
        title: String,
        description: String
    ): Pair<CertificateEntity, File>? {
        val profile = dao.getProfileById(profileId) ?: return null
        val certCode = PersianUtils.generateCertificateCode(profileId)
        val now = System.currentTimeMillis()
        val file = PdfGenerator.generateCertificatePdf(
            context = context,
            studentName = profile.name,
            title = title,
            description = description,
            certCode = certCode,
            issuedAtMs = now
        )
        val entity = CertificateEntity(
            profileId = profileId,
            studentName = profile.name,
            title = title,
            description = description,
            certCode = certCode,
            issuedAt = now,
            filePath = file.absolutePath
        )
        val insertedId = dao.insertCertificate(entity).toInt()
        dao.insertActivityLog(
            ActivityLogEntity(
                profileId = profileId,
                type = "certificate",
                title = "صدور گواهینامه: $title",
                points = 0
            )
        )
        return entity.copy(id = insertedId) to file
    }

    suspend fun exportReportCardPdf(profileId: Int): File? {
        val profile = dao.getProfileById(profileId) ?: return null
        val lessons = dao.getLessonProgressList(profileId)
        val attempts = dao.getQuizAttemptsList(profileId)
        val achievements = dao.getEarnedAchievementIds(profileId)
        return PdfGenerator.generateReportCardPdf(
            context = context,
            profile = profile,
            lessons = lessons,
            totalLessonsCount = CurriculumContent.lessons.size,
            attempts = attempts,
            earnedAchievementsCount = achievements.size,
            totalAchievementsCount = LabsAndGamesContent.achievements.size
        )
    }

    suspend fun addAssignment(profileId: Int, title: String, targetRoute: String, note: String) {
        dao.insertAssignment(
            TeacherAssignmentEntity(
                profileId = profileId,
                title = title.trim(),
                targetRoute = targetRoute,
                note = note.trim()
            )
        )
    }

    suspend fun setAssignmentCompleted(id: Int, completed: Boolean) = dao.setAssignmentCompleted(id, completed)
    suspend fun deleteAssignment(id: Int) = dao.deleteAssignment(id)

    suspend fun addCustomQuestion(
        category: String,
        difficulty: String,
        question: String,
        optionA: String,
        optionB: String,
        optionC: String,
        optionD: String,
        correctIndex: Int,
        explanation: String
    ) {
        dao.insertCustomQuestion(
            CustomQuestionEntity(
                category = category,
                difficulty = difficulty,
                question = question.trim(),
                optionA = optionA.trim(),
                optionB = optionB.trim(),
                optionC = optionC.trim(),
                optionD = optionD.trim(),
                correctIndex = correctIndex.coerceIn(0, 3),
                explanation = explanation.trim()
            )
        )
    }

    suspend fun deleteCustomQuestion(id: Int) = dao.deleteCustomQuestion(id)

    suspend fun resetProfileProgress(profileId: Int) {
        val p = dao.getProfileById(profileId) ?: return
        dao.clearLessonProgress(profileId)
        dao.clearQuizAttempts(profileId)
        dao.clearDescriptiveAnswers(profileId)
        dao.clearActivityLogs(profileId)
        dao.clearAchievements(profileId)
        dao.clearCertificates(profileId)
        dao.updateProfile(
            p.copy(xp = 0, completedAssemblies = 0, solvedTroubleshooting = 0, gamesWon = 0)
        )
    }
}
