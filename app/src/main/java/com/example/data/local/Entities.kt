package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_profiles")
data class StudentProfileEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val gradeOrGroup: String,
    val xp: Int = 0,
    val dailyGoalMinutes: Int = 20,
    val avatarColorIndex: Int = 0,
    val isGuest: Boolean = false,
    val completedAssemblies: Int = 0,
    val solvedTroubleshooting: Int = 0,
    val gamesWon: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "lesson_progress",
    primaryKeys = ["profileId", "lessonId"]
)
data class LessonProgressEntity(
    val profileId: Int,
    val lessonId: String,
    val completed: Boolean = false,
    val exerciseSolved: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val profileId: Int,
    val quizTitle: String,
    val category: String,
    val difficulty: String,
    val type: String,
    val score: Int,
    val total: Int,
    val durationSeconds: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "descriptive_answers")
data class DescriptiveAnswerEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val profileId: Int,
    val questionId: String,
    val questionText: String,
    val studentAnswer: String,
    val modelAnswer: String,
    val teacherScore: Int? = null, // 0..20 or null when ungraded
    val teacherNote: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "activity_logs")
data class ActivityLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val profileId: Int,
    val type: String,
    val title: String,
    val points: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "earned_achievements",
    primaryKeys = ["profileId", "achievementId"]
)
data class EarnedAchievementEntity(
    val profileId: Int,
    val achievementId: String,
    val earnedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "certificates")
data class CertificateEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val profileId: Int,
    val studentName: String,
    val title: String,
    val description: String,
    val certCode: String,
    val issuedAt: Long = System.currentTimeMillis(),
    val filePath: String = ""
)

@Entity(tableName = "teacher_assignments")
data class TeacherAssignmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val profileId: Int,
    val title: String,
    val targetRoute: String,
    val note: String,
    val completed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_questions")
data class CustomQuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String,
    val difficulty: String,
    val question: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val explanation: String,
    val createdAt: Long = System.currentTimeMillis()
)
