package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface HardwareLabDao {
    // Profiles
    @Query("SELECT * FROM student_profiles ORDER BY id ASC")
    fun getAllProfiles(): Flow<List<StudentProfileEntity>>

    @Query("SELECT * FROM student_profiles WHERE id = :profileId LIMIT 1")
    fun observeProfile(profileId: Int): Flow<StudentProfileEntity?>

    @Query("SELECT * FROM student_profiles WHERE id = :profileId LIMIT 1")
    suspend fun getProfileById(profileId: Int): StudentProfileEntity?

    @Query("SELECT COUNT(*) FROM student_profiles")
    suspend fun getProfileCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: StudentProfileEntity): Long

    @Update
    suspend fun updateProfile(profile: StudentProfileEntity)

    @Query("DELETE FROM student_profiles WHERE id = :profileId")
    suspend fun deleteProfileById(profileId: Int)

    @Query("UPDATE student_profiles SET xp = xp + :delta WHERE id = :profileId")
    suspend fun addXp(profileId: Int, delta: Int)

    @Query("UPDATE student_profiles SET completedAssemblies = completedAssemblies + 1 WHERE id = :profileId")
    suspend fun incrementAssemblies(profileId: Int)

    @Query("UPDATE student_profiles SET solvedTroubleshooting = solvedTroubleshooting + 1 WHERE id = :profileId")
    suspend fun incrementTroubleshooting(profileId: Int)

    @Query("UPDATE student_profiles SET gamesWon = gamesWon + 1 WHERE id = :profileId")
    suspend fun incrementGamesWon(profileId: Int)

    // Lesson Progress
    @Query("SELECT * FROM lesson_progress WHERE profileId = :profileId")
    fun observeLessonProgress(profileId: Int): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE profileId = :profileId")
    suspend fun getLessonProgressList(profileId: Int): List<LessonProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(progress: LessonProgressEntity)

    @Query("DELETE FROM lesson_progress WHERE profileId = :profileId")
    suspend fun clearLessonProgress(profileId: Int)

    // Quiz Attempts
    @Query("SELECT * FROM quiz_attempts WHERE profileId = :profileId ORDER BY timestamp DESC")
    fun observeQuizAttempts(profileId: Int): Flow<List<QuizAttemptEntity>>

    @Query("SELECT * FROM quiz_attempts WHERE profileId = :profileId ORDER BY timestamp DESC")
    suspend fun getQuizAttemptsList(profileId: Int): List<QuizAttemptEntity>

    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun observeAllQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity): Long

    @Query("DELETE FROM quiz_attempts WHERE profileId = :profileId")
    suspend fun clearQuizAttempts(profileId: Int)

    // Descriptive Answers
    @Query("SELECT * FROM descriptive_answers WHERE profileId = :profileId ORDER BY timestamp DESC")
    fun observeDescriptiveAnswers(profileId: Int): Flow<List<DescriptiveAnswerEntity>>

    @Query("SELECT * FROM descriptive_answers ORDER BY timestamp DESC")
    fun observeAllDescriptiveAnswers(): Flow<List<DescriptiveAnswerEntity>>

    @Insert
    suspend fun insertDescriptiveAnswer(answer: DescriptiveAnswerEntity): Long

    @Query("UPDATE descriptive_answers SET teacherScore = :score, teacherNote = :note WHERE id = :id")
    suspend fun gradeDescriptiveAnswer(id: Int, score: Int, note: String)

    @Query("DELETE FROM descriptive_answers WHERE profileId = :profileId")
    suspend fun clearDescriptiveAnswers(profileId: Int)

    // Activity Logs
    @Query("SELECT * FROM activity_logs WHERE profileId = :profileId ORDER BY timestamp DESC LIMIT 40")
    fun observeActivityLogs(profileId: Int): Flow<List<ActivityLogEntity>>

    @Insert
    suspend fun insertActivityLog(log: ActivityLogEntity)

    @Query("DELETE FROM activity_logs WHERE profileId = :profileId")
    suspend fun clearActivityLogs(profileId: Int)

    // Earned Achievements
    @Query("SELECT * FROM earned_achievements WHERE profileId = :profileId ORDER BY earnedAt DESC")
    fun observeEarnedAchievements(profileId: Int): Flow<List<EarnedAchievementEntity>>

    @Query("SELECT achievementId FROM earned_achievements WHERE profileId = :profileId")
    suspend fun getEarnedAchievementIds(profileId: Int): List<String>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAchievement(achievement: EarnedAchievementEntity): Long

    @Query("DELETE FROM earned_achievements WHERE profileId = :profileId")
    suspend fun clearAchievements(profileId: Int)

    // Certificates
    @Query("SELECT * FROM certificates WHERE profileId = :profileId ORDER BY issuedAt DESC")
    fun observeCertificates(profileId: Int): Flow<List<CertificateEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCertificate(certificate: CertificateEntity): Long

    @Query("DELETE FROM certificates WHERE profileId = :profileId")
    suspend fun clearCertificates(profileId: Int)

    // Teacher Assignments
    @Query("SELECT * FROM teacher_assignments WHERE profileId = :profileId ORDER BY createdAt DESC")
    fun observeAssignmentsForProfile(profileId: Int): Flow<List<TeacherAssignmentEntity>>

    @Query("SELECT * FROM teacher_assignments ORDER BY createdAt DESC")
    fun observeAllAssignments(): Flow<List<TeacherAssignmentEntity>>

    @Insert
    suspend fun insertAssignment(assignment: TeacherAssignmentEntity): Long

    @Query("UPDATE teacher_assignments SET completed = :completed WHERE id = :id")
    suspend fun setAssignmentCompleted(id: Int, completed: Boolean)

    @Query("DELETE FROM teacher_assignments WHERE id = :id")
    suspend fun deleteAssignment(id: Int)

    @Query("DELETE FROM teacher_assignments WHERE profileId = :profileId")
    suspend fun clearAssignmentsForProfile(profileId: Int)

    // Custom Teacher Questions
    @Query("SELECT * FROM custom_questions ORDER BY createdAt DESC")
    fun observeCustomQuestions(): Flow<List<CustomQuestionEntity>>

    @Insert
    suspend fun insertCustomQuestion(question: CustomQuestionEntity): Long

    @Query("DELETE FROM custom_questions WHERE id = :id")
    suspend fun deleteCustomQuestion(id: Int)
}
