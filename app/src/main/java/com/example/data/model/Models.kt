package com.example.data.model

import androidx.annotation.DrawableRes

enum class DifficultyLevel(val titleFa: String) {
    BEGINNER("مقدماتی"),
    INTERMEDIATE("متوسط"),
    ADVANCED("پیشرفته")
}

enum class LessonCategory(val titleFa: String, val english: String) {
    MOTHERBOARD("مادربرد", "Motherboard"),
    CPU("پردازنده", "CPU")
}

data class ComparisonRow(
    val feature: String,
    val values: List<String>
)

data class ComparisonTable(
    val title: String,
    val headers: List<String>,
    val rows: List<ComparisonRow>
)

data class LessonExercise(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class ReviewQuestion(
    val question: String,
    val answer: String
)

data class Lesson(
    val id: String,
    val chapterNumber: Int,
    val orderInChapter: Int,
    val category: LessonCategory,
    val titleFa: String,
    val titleEn: String,
    val difficulty: DifficultyLevel,
    val estimatedMinutes: Int,
    @DrawableRes val imageRes: Int,
    val definition: String,
    val purposeAndBody: String,
    val applications: List<String>,
    val technicalSpecs: List<String>,
    val realExamples: List<String>,
    val commonMistakes: List<String>,
    val summary: String,
    val comparisonTable: ComparisonTable? = null,
    val exercise: LessonExercise,
    val reviewQuestions: List<ReviewQuestion>,
    val xpReward: Int = 40
)

data class Chapter(
    val number: Int,
    val category: LessonCategory,
    val titleFa: String,
    val titleEn: String,
    val description: String,
    @DrawableRes val coverRes: Int
)

enum class QuestionType(val titleFa: String) {
    MCQ("چهارگزینه‌ای"),
    TRUE_FALSE("صحیح / غلط"),
    DESCRIPTIVE("تشریحی")
}

data class QuizQuestion(
    val id: String,
    val category: String, // "مادربرد", "پردازنده", "جامع"
    val difficulty: DifficultyLevel,
    val type: QuestionType,
    val question: String,
    val options: List<String> = emptyList(),
    val correctIndex: Int = 0, // For MCQ and TRUE_FALSE (0 = صحیح, 1 = غلط)
    val explanation: String,
    val modelAnswer: String = "",
    val rubricCriteria: List<String> = emptyList(),
    val isCustom: Boolean = false
)

data class GlossaryEntry(
    val id: String,
    val termFa: String,
    val termEn: String,
    val category: String,
    val definition: String,
    val practicalNote: String,
    val relatedComponent: String,
    val relatedLessonId: String?
)

data class FaqEntry(
    val id: String,
    val question: String,
    val keywords: List<String>,
    val answer: String,
    val category: String,
    val relatedLessonId: String?
)

data class LabComponent3D(
    val id: String,
    val nameFa: String,
    val nameEn: String,
    val shortRole: String,
    val detailedExplanation: String,
    val specsSummary: String,
    val connectedTo: List<String>,
    val relatedLessonId: String?,
    // 3D base coordinates in normalized case space (-1..1)
    val cx: Float,
    val cy: Float,
    val cz: Float,
    val w: Float,
    val h: Float,
    val d: Float,
    // Offset vector applied during Exploded View
    val ex: Float,
    val ey: Float,
    val ez: Float,
    val colorHex: Long
)

data class AssemblyOption(
    val id: String,
    val slot: AssemblySlot,
    val nameFa: String,
    val nameEn: String,
    val specsTag: String,
    val socket: String = "",
    val formFactor: String = "",
    val ramType: String = "",
    val wattage: Int = 0,
    val description: String
)

enum class AssemblySlot(val step: Int, val titleFa: String, val instruction: String) {
    MOTHERBOARD(1, "مادربرد", "مادربرد مناسب با فرم‌فاکتور و سوکت دلخواه را انتخاب کنید."),
    CPU(2, "پردازنده (CPU)", "پردازنده‌ای با سوکت همسان با مادربرد روی سوکت نصب کنید."),
    RAM(3, "حافظه رم (RAM)", "ماژول رم سازگار با نسل حافظه مادربرد (DDR4/DDR5) را انتخاب کنید."),
    COOLER(4, "خنک‌کننده", "خنک‌کننده مناسب برای دفع حرارت پردازنده نصب کنید."),
    STORAGE(5, "حافظه ذخیره‌سازی", "حافظه SSD یا HDD را در اسلات M.2 یا درگاه SATA نصب کنید."),
    GPU(6, "کارت گرافیک (GPU)", "کارت گرافیک را در شکاف PCIe x16 نزدیک‌تر به پردازنده جا بزنید."),
    PSU(7, "منبع تغذیه (PSU)", "پاور با توان کافی انتخاب کرده و کابل‌های ۲۴ پین، ۸ پین CPU و PCIe را متصل کنید."),
    CABLES(8, "اتصال کابل‌ها و تست POST", "کابل‌های اصلی تغذیه را بررسی و سیستم را روشن کنید.")
}

data class TroubleshootingScenario(
    val id: String,
    val title: String,
    val difficulty: DifficultyLevel,
    val symptom: String,
    val indicators: List<String>,
    val clues: List<String>,
    val options: List<String>,
    val correctOptionIndex: Int,
    val technicalReason: String,
    val preventionTip: String
)

data class MotherboardHotspot(
    val id: String,
    val nameFa: String,
    val nameEn: String,
    // Normalized coordinates on img_motherboard_top (0..1)
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float,
    val hint: String,
    val explanation: String
)

data class HardwareErrorCase(
    val id: String,
    val title: String,
    val items: List<HardwareErrorItem>,
    val summaryExplanation: String
)

data class HardwareErrorItem(
    val id: String,
    val label: String,
    val detail: String,
    val isError: Boolean,
    val correction: String
)

data class AchievementDef(
    val id: String,
    val titleFa: String,
    val titleEn: String,
    val description: String,
    val targetLabel: String,
    val iconKey: String,
    val xpBonus: Int
)

data class MediaGuideStep(
    val title: String,
    val caption: String,
    val tip: String,
    @DrawableRes val imageRes: Int
)

data class MediaGuide(
    val id: String,
    val title: String,
    val category: String,
    val durationLabel: String,
    val description: String,
    @DrawableRes val coverRes: Int,
    val steps: List<MediaGuideStep>
)
