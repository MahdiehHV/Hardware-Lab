package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.content.LabsAndGamesContent
import com.example.data.local.ActivityLogEntity
import com.example.data.local.AppPreferences
import com.example.data.local.CertificateEntity
import com.example.data.local.CustomQuestionEntity
import com.example.data.local.DescriptiveAnswerEntity
import com.example.data.local.EarnedAchievementEntity
import com.example.data.local.HardwareLabDatabase
import com.example.data.local.LessonProgressEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.model.DifficultyLevel
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion
import com.example.data.repository.HardwareLabRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.File

sealed class AppUiEvent {
    data class ToastMessage(val text: String) : AppUiEvent()
    data class PdfReady(val file: File, val title: String) : AppUiEvent()
}

@OptIn(ExperimentalCoroutinesApi::class)
class HardwareLabViewModel(application: Application) : AndroidViewModel(application) {

    private val db = HardwareLabDatabase.getInstance(application)
    private val prefsManager = PreferencesManager(application)
    private val repository = HardwareLabRepository(application, db.hardwareLabDao(), prefsManager)

    private val _events = MutableSharedFlow<AppUiEvent>(extraBufferCapacity = 8)
    val events: SharedFlow<AppUiEvent> = _events.asSharedFlow()

    val preferences: StateFlow<AppPreferences> = repository.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, AppPreferences())

    val allProfiles: StateFlow<List<StudentProfileEntity>> = repository.allProfilesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activeProfileId: StateFlow<Int> = preferences
        .map { it.activeProfileId }
        .stateIn(viewModelScope, SharingStarted.Eagerly, 1)

    val activeProfile: StateFlow<StudentProfileEntity?> = activeProfileId
        .flatMapLatest { repository.observeProfile(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val lessonProgress: StateFlow<List<LessonProgressEntity>> = activeProfileId
        .flatMapLatest { repository.observeLessonProgress(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizAttempts: StateFlow<List<QuizAttemptEntity>> = activeProfileId
        .flatMapLatest { repository.observeQuizAttempts(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val descriptiveAnswers: StateFlow<List<DescriptiveAnswerEntity>> = activeProfileId
        .flatMapLatest { repository.observeDescriptiveAnswers(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activityLogs: StateFlow<List<ActivityLogEntity>> = activeProfileId
        .flatMapLatest { repository.observeActivityLogs(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val earnedAchievements: StateFlow<List<EarnedAchievementEntity>> = activeProfileId
        .flatMapLatest { repository.observeEarnedAchievements(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val certificates: StateFlow<List<CertificateEntity>> = activeProfileId
        .flatMapLatest { repository.observeCertificates(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val myAssignments: StateFlow<List<TeacherAssignmentEntity>> = activeProfileId
        .flatMapLatest { repository.observeAssignmentsForProfile(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Teacher-wide streams
    val allAssignments: StateFlow<List<TeacherAssignmentEntity>> = repository.allAssignmentsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allQuizAttempts: StateFlow<List<QuizAttemptEntity>> = repository.allQuizAttemptsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allDescriptiveAnswers: StateFlow<List<DescriptiveAnswerEntity>> = repository.allDescriptiveAnswersFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val customQuestionEntities: StateFlow<List<CustomQuestionEntity>> = repository.customQuestionsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val customQuizQuestions: StateFlow<List<QuizQuestion>> = customQuestionEntities
        .map { list ->
            list.map { e ->
                QuizQuestion(
                    id = "custom_${e.id}",
                    category = e.category,
                    difficulty = when (e.difficulty) {
                        "متوسط" -> DifficultyLevel.INTERMEDIATE
                        "پیشرفته" -> DifficultyLevel.ADVANCED
                        else -> DifficultyLevel.BEGINNER
                    },
                    type = QuestionType.MCQ,
                    question = e.question,
                    options = listOf(e.optionA, e.optionB, e.optionC, e.optionD),
                    correctIndex = e.correctIndex.coerceIn(0, 3),
                    explanation = e.explanation.ifBlank { "سوال اضافه‌شده توسط هنرآموز." },
                    isCustom = true
                )
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Optional teacher unlock kept only for session
    private val _isTeacherUnlocked = MutableStateFlow(false)
    val isTeacherUnlocked: StateFlow<Boolean> = _isTeacherUnlocked

    init {
        viewModelScope.launch {
            repository.ensureDefaultProfile()
        }
    }

    private fun announceAchievements(ids: List<String>) {
        if (ids.isEmpty()) return
        val titles = ids.mapNotNull { id -> LabsAndGamesContent.achievements.find { it.id == id }?.titleFa }
        if (titles.isNotEmpty()) {
            _events.tryEmit(AppUiEvent.ToastMessage("دستاورد جدید باز شد: ${titles.joinToString("، ")}"))
        }
    }

    fun markLessonCompleted(lessonId: String, exerciseSolved: Boolean) {
        val pid = activeProfileId.value
        viewModelScope.launch {
            val newly = repository.markLessonCompleted(pid, lessonId, exerciseSolved)
            _events.tryEmit(AppUiEvent.ToastMessage("درس با موفقیت ثبت و امتیاز آن اضافه شد."))
            announceAchievements(newly)
        }
    }

    fun recordQuizAttempt(
        quizTitle: String,
        category: String,
        difficulty: String,
        type: String,
        score: Int,
        total: Int,
        durationSeconds: Int
    ) {
        val pid = activeProfileId.value
        viewModelScope.launch {
            val newly = repository.recordQuizAttempt(pid, quizTitle, category, difficulty, type, score, total, durationSeconds)
            announceAchievements(newly)
        }
    }

    fun saveDescriptiveAnswer(question: QuizQuestion, answer: String) {
        val pid = activeProfileId.value
        viewModelScope.launch {
            repository.saveDescriptiveAnswer(pid, question.id, question.question, answer, question.modelAnswer)
            _events.tryEmit(AppUiEvent.ToastMessage("پاسخ تشریحی به‌صورت آفلاین ذخیره شد (+۲۵ XP)."))
        }
    }

    fun recordAssemblySuccess(summary: String) {
        val pid = activeProfileId.value
        viewModelScope.launch {
            val newly = repository.recordAssemblySuccess(pid, summary)
            _events.tryEmit(AppUiEvent.ToastMessage("مونتاژ مجازی موفق ثبت شد (+۸۰ XP)!"))
            announceAchievements(newly)
        }
    }

    fun recordTroubleshootingSolved(title: String) {
        val pid = activeProfileId.value
        viewModelScope.launch {
            val newly = repository.recordTroubleshootingSolved(pid, title)
            _events.tryEmit(AppUiEvent.ToastMessage("عیب‌یابی موفق ثبت شد (+۵۰ XP)!"))
            announceAchievements(newly)
        }
    }

    fun recordGameWon(gameName: String, xp: Int = 40) {
        val pid = activeProfileId.value
        viewModelScope.launch {
            val newly = repository.recordGameWon(pid, gameName, xp)
            _events.tryEmit(AppUiEvent.ToastMessage("برد ثبت شد (+$xp XP)!"))
            announceAchievements(newly)
        }
    }

    fun issueCertificate(title: String, description: String) {
        val pid = activeProfileId.value
        viewModelScope.launch {
            val result = repository.issueCertificate(pid, title, description)
            if (result != null) {
                _events.tryEmit(AppUiEvent.ToastMessage("گواهینامه PDF آفلاین صادر و ذخیره شد!"))
                _events.tryEmit(AppUiEvent.PdfReady(result.second, title))
            }
        }
    }

    fun exportReportCard(profileId: Int = activeProfileId.value) {
        viewModelScope.launch {
            val file = repository.exportReportCardPdf(profileId)
            if (file != null) {
                _events.tryEmit(AppUiEvent.ToastMessage("کارنامه PDF آفلاین با موفقیت تولید شد."))
                _events.tryEmit(AppUiEvent.PdfReady(file, "کارنامه پیشرفت تحصیلی"))
            }
        }
    }

    fun createProfile(name: String, grade: String, switchToIt: Boolean = true) {
        if (name.isBlank()) {
            _events.tryEmit(AppUiEvent.ToastMessage("نام دانش‌آموز را وارد کنید."))
            return
        }
        viewModelScope.launch {
            val colorIndex = (allProfiles.value.size) % 6
            val id = repository.createProfile(name, grade, colorIndex)
            if (switchToIt) repository.switchProfile(id)
            _events.tryEmit(AppUiEvent.ToastMessage("پروفایل محلی «${name.trim()}» ایجاد شد."))
        }
    }

    fun switchProfile(profileId: Int) {
        viewModelScope.launch {
            repository.switchProfile(profileId)
            _events.tryEmit(AppUiEvent.ToastMessage("پروفایل فعال تغییر کرد."))
        }
    }

    fun deleteProfile(profileId: Int) {
        val profiles = allProfiles.value
        if (profiles.size <= 1) {
            _events.tryEmit(AppUiEvent.ToastMessage("حداقل یک پروفایل محلی باید باقی بماند."))
            return
        }
        viewModelScope.launch {
            repository.deleteProfile(profileId)
            if (activeProfileId.value == profileId) {
                val fallback = profiles.firstOrNull { it.id != profileId }?.id ?: 1
                repository.switchProfile(fallback)
            }
            _events.tryEmit(AppUiEvent.ToastMessage("پروفایل حذف شد."))
        }
    }

    fun resetActiveProfileProgress() {
        val pid = activeProfileId.value
        viewModelScope.launch {
            repository.resetProfileProgress(pid)
            _events.tryEmit(AppUiEvent.ToastMessage("پیشرفت پروفایل فعال بازنشانی شد."))
        }
    }

    fun updateDailyGoal(minutes: Int) {
        val pid = activeProfileId.value
        viewModelScope.launch {
            repository.updateProfileGoal(pid, minutes)
        }
    }

    fun updateFontScale(scale: Float) {
        viewModelScope.launch { repository.setFontScale(scale) }
    }

    fun updateGlowEffects(enabled: Boolean) {
        viewModelScope.launch { repository.setGlowEffects(enabled) }
    }

    fun updateHapticsEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setHapticsEnabled(enabled) }
    }

    fun unlockTeacherPanel(pin: String): Boolean {
        val valid = pin == preferences.value.teacherPin
        _isTeacherUnlocked.value = valid
        return valid
    }

    fun lockTeacherPanel() {
        _isTeacherUnlocked.value = false
    }

    fun changeTeacherPin(oldPin: String, newPin: String): Boolean {
        if (oldPin != preferences.value.teacherPin) {
            _events.tryEmit(AppUiEvent.ToastMessage("رمز فعلی نادرست است."))
            return false
        }
        if (newPin.length < 4) {
            _events.tryEmit(AppUiEvent.ToastMessage("رمز جدید باید حداقل ۴ رقم باشد."))
            return false
        }
        viewModelScope.launch {
            repository.setTeacherPin(newPin)
            _events.tryEmit(AppUiEvent.ToastMessage("رمز پنل هنرآموز با موفقیت تغییر کرد."))
        }
        return true
    }

    fun addTeacherAssignment(profileId: Int, title: String, targetRoute: String, note: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.addAssignment(profileId, title, targetRoute, note)
            _events.tryEmit(AppUiEvent.ToastMessage("تکلیف محلی برای دانش‌آموز ثبت شد."))
        }
    }

    fun toggleAssignmentCompleted(id: Int, completed: Boolean) {
        viewModelScope.launch { repository.setAssignmentCompleted(id, completed) }
    }

    fun deleteAssignment(id: Int) {
        viewModelScope.launch { repository.deleteAssignment(id) }
    }

    fun gradeDescriptiveAnswer(id: Int, score: Int, note: String) {
        viewModelScope.launch {
            repository.gradeDescriptiveAnswer(id, score, note)
            _events.tryEmit(AppUiEvent.ToastMessage("نمره و نظر هنرآموز ذخیره شد."))
        }
    }

    fun addCustomQuestion(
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
        if (question.isBlank() || optionA.isBlank() || optionB.isBlank() || optionC.isBlank() || optionD.isBlank()) {
            _events.tryEmit(AppUiEvent.ToastMessage("لطفاً متن سوال و تمام ۴ گزینه را تکمیل کنید."))
            return
        }
        viewModelScope.launch {
            repository.addCustomQuestion(category, difficulty, question, optionA, optionB, optionC, optionD, correctIndex, explanation)
            _events.tryEmit(AppUiEvent.ToastMessage("سوال جدید به بانک آزمون آفلاین اضافه شد."))
        }
    }

    fun deleteCustomQuestion(id: Int) {
        viewModelScope.launch {
            repository.deleteCustomQuestion(id)
            _events.tryEmit(AppUiEvent.ToastMessage("سوال حذف شد."))
        }
    }
}
