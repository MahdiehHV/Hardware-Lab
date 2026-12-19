package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        StudentProfileEntity::class,
        LessonProgressEntity::class,
        QuizAttemptEntity::class,
        DescriptiveAnswerEntity::class,
        ActivityLogEntity::class,
        EarnedAchievementEntity::class,
        CertificateEntity::class,
        TeacherAssignmentEntity::class,
        CustomQuestionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class HardwareLabDatabase : RoomDatabase() {
    abstract fun hardwareLabDao(): HardwareLabDao

    companion object {
        @Volatile
        private var INSTANCE: HardwareLabDatabase? = null

        fun getInstance(context: Context): HardwareLabDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    HardwareLabDatabase::class.java,
                    "hardware_lab_offline.db"
                ).fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
