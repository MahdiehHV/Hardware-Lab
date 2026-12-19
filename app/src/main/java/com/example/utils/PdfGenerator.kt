package com.example.utils

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentProfileEntity
import java.io.File
import java.io.FileOutputStream

object PdfGenerator {

    private fun getPersianTypeface(context: Context): Typeface {
        return ResourcesCompat.getFont(context, R.font.vazirmatn) ?: Typeface.DEFAULT
    }

    private fun exportsDir(context: Context): File {
        val dir = File(context.filesDir, "exports")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun generateCertificatePdf(
        context: Context,
        studentName: String,
        title: String,
        description: String,
        certCode: String,
        issuedAtMs: Long
    ): File {
        val pdf = PdfDocument()
        // A4 Landscape (842 x 595 pt)
        val width = 842
        val height = 595
        val pageInfo = PdfDocument.PageInfo.Builder(width, height, 1).create()
        val page = pdf.startPage(pageInfo)
        val canvas: Canvas = page.canvas
        val typeface = getPersianTypeface(context)

        // Deep dark futuristic frame background
        val bgPaint = Paint().apply { color = Color.parseColor("#0B0B14") }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

        // Outer neon purple border
        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#A855F7")
            style = Paint.Style.STROKE
            strokeWidth = 6f
        }
        canvas.drawRoundRect(RectF(26f, 26f, width - 26f, height - 26f), 20f, 20f, borderPaint)

        // Inner electric blue border
        val innerBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#3B82F6")
            style = Paint.Style.STROKE
            strokeWidth = 2f
        }
        canvas.drawRoundRect(RectF(40f, 40f, width - 40f, height - 40f), 14f, 14f, innerBorder)

        // Subtle header pill
        val pillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#181A2C")
            style = Paint.Style.FILL
        }
        canvas.drawRoundRect(RectF(width / 2f - 170f, 64f, width / 2f + 170f, 108f), 22f, 22f, pillPaint)

        val brandPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.parseColor("#22D3EE")
            textSize = 20f
            textAlign = Paint.Align.CENTER
            isFakeBoldText = true
        }
        canvas.drawText("HARDWARE LAB  •  آزمایشگاه سخت‌افزار", width / 2f, 93f, brandPaint)

        val headingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.parseColor("#E9D5FF")
            textSize = 34f
            textAlign = Paint.Align.CENTER
            isFakeBoldText = true
        }
        canvas.drawText("گواهینامه پایان دوره و مهارت", width / 2f, 168f, headingPaint)

        val subPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.parseColor("#94A3B8")
            textSize = 16f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("بدین‌وسیله گواهی می‌شود هنرجو / دانش‌آموز گرامی", width / 2f, 218f, subPaint)

        val namePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.WHITE
            textSize = 36f
            textAlign = Paint.Align.CENTER
            isFakeBoldText = true
        }
        canvas.drawText(studentName, width / 2f, 274f, namePaint)

        // Divider line under name
        val linePaint = Paint().apply {
            color = Color.parseColor("#A855F7")
            strokeWidth = 2f
        }
        canvas.drawLine(width / 2f - 180f, 294f, width / 2f + 180f, 294f, linePaint)

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.parseColor("#60A5FA")
            textSize = 24f
            textAlign = Paint.Align.CENTER
            isFakeBoldText = true
        }
        canvas.drawText(title, width / 2f, 342f, titlePaint)

        val descPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.parseColor("#CBD5E1")
            textSize = 16f
        }
        val descLayout = StaticLayout.Builder
            .obtain(description, 0, description.length, descPaint, 620)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(6f, 1f)
            .build()
        canvas.save()
        canvas.translate((width - 620) / 2f, 368f)
        descLayout.draw(canvas)
        canvas.restore()

        // Footer metadata
        val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.parseColor("#CBD5E1")
            textSize = 14f
            textAlign = Paint.Align.LEFT
        }
        val jalaliDate = PersianUtils.formatJalaliDate(issuedAtMs)
        canvas.drawText("کد گواهینامه: $certCode", 72f, 515f, metaPaint)
        canvas.drawText("وضعیت: صادرشده به‌صورت آفلاین در دستگاه", 72f, 540f, metaPaint)

        metaPaint.textAlign = Paint.Align.RIGHT
        canvas.drawText("تاریخ صدور: $jalaliDate", width - 72f, 515f, metaPaint)
        canvas.drawText("Hardware Lab Offline Edition", width - 72f, 540f, metaPaint)

        pdf.finishPage(page)

        val file = File(exportsDir(context), "certificate_${certCode.replace("-", "_")}.pdf")
        FileOutputStream(file).use { pdf.writeTo(it) }
        pdf.close()
        return file
    }

    fun generateReportCardPdf(
        context: Context,
        profile: StudentProfileEntity,
        lessons: List<LessonProgressEntity>,
        totalLessonsCount: Int,
        attempts: List<QuizAttemptEntity>,
        earnedAchievementsCount: Int,
        totalAchievementsCount: Int
    ): File {
        val pdf = PdfDocument()
        // A4 Portrait (595 x 842 pt)
        val width = 595
        val height = 842
        val pageInfo = PdfDocument.PageInfo.Builder(width, height, 1).create()
        val page = pdf.startPage(pageInfo)
        val canvas = page.canvas
        val typeface = getPersianTypeface(context)

        canvas.drawColor(Color.WHITE)

        // Header banner
        val headerPaint = Paint().apply { color = Color.parseColor("#0B0B14") }
        canvas.drawRect(0f, 0f, width.toFloat(), 118f, headerPaint)

        val accentBar = Paint().apply { color = Color.parseColor("#A855F7") }
        canvas.drawRect(0f, 118f, width.toFloat(), 124f, accentBar)

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.WHITE
            textSize = 24f
            textAlign = Paint.Align.RIGHT
            isFakeBoldText = true
        }
        canvas.drawText("کارنامه پیشرفت تحصیلی - Hardware Lab", width - 36f, 56f, titlePaint)

        val subPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.parseColor("#60A5FA")
            textSize = 14f
            textAlign = Paint.Align.RIGHT
        }
        canvas.drawText("گزارش آفلاین • تاریخ: ${PersianUtils.formatJalaliDate()}", width - 36f, 88f, subPaint)

        val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.parseColor("#0F172A")
            textSize = 14f
            textAlign = Paint.Align.RIGHT
        }
        val boldPaint = Paint(bodyPaint).apply { isFakeBoldText = true; textSize = 16f }

        var y = 164f
        canvas.drawText("مشخصات دانش‌آموز", width - 36f, y, boldPaint)
        y += 28f
        canvas.drawText("نام و نام خانوادگی: ${profile.name}", width - 36f, y, bodyPaint)
        y += 24f
        canvas.drawText("پایه / گروه: ${profile.gradeOrGroup}", width - 36f, y, bodyPaint)
        y += 24f
        val level = PersianUtils.levelFromXp(profile.xp)
        canvas.drawText(
            "امتیاز تجربه: ${PersianUtils.formatNumber(profile.xp)} XP   |   سطح: ${PersianUtils.formatNumber(level)} (${PersianUtils.levelTitle(level)})",
            width - 36f,
            y,
            bodyPaint
        )

        y += 38f
        val cardBg = Paint().apply { color = Color.parseColor("#F1F5F9") }
        canvas.drawRoundRect(RectF(36f, y, width - 36f, y + 128f), 12f, 12f, cardBg)

        val completedLessons = lessons.count { it.completed }
        val avgScore = if (attempts.isEmpty()) 0 else {
            attempts.map { if (it.total == 0) 0 else (it.score * 100) / it.total }.average().toInt()
        }

        y += 30f
        canvas.drawText("خلاصه عملکرد آموزشی", width - 54f, y, boldPaint)
        y += 26f
        canvas.drawText(
            "دروس تکمیل‌شده: ${PersianUtils.formatNumber(completedLessons)} از ${PersianUtils.formatNumber(totalLessonsCount)}",
            width - 54f, y, bodyPaint
        )
        canvas.drawText(
            "میانگین آزمون‌ها: ${PersianUtils.formatPercent(avgScore)}",
            250f, y, bodyPaint
        )
        y += 24f
        canvas.drawText(
            "مونتاژهای موفق: ${PersianUtils.formatNumber(profile.completedAssemblies)}",
            width - 54f, y, bodyPaint
        )
        canvas.drawText(
            "عیب‌یابی‌های حل‌شده: ${PersianUtils.formatNumber(profile.solvedTroubleshooting)}",
            250f, y, bodyPaint
        )
        y += 24f
        canvas.drawText(
            "دستاوردها: ${PersianUtils.formatNumber(earnedAchievementsCount)} از ${PersianUtils.formatNumber(totalAchievementsCount)}",
            width - 54f, y, bodyPaint
        )
        canvas.drawText(
            "بازی‌های برنده: ${PersianUtils.formatNumber(profile.gamesWon)}",
            250f, y, bodyPaint
        )

        y += 58f
        canvas.drawText("تاریخچه اخیر آزمون‌ها", width - 36f, y, boldPaint)
        y += 26f

        if (attempts.isEmpty()) {
            val mutedPaint = Paint(bodyPaint).apply { color = Color.parseColor("#64748B") }
            canvas.drawText("هنوز هیچ آزمونی ثبت نشده است.", width - 36f, y, mutedPaint)
        } else {
            val linePaint = Paint().apply { color = Color.parseColor("#CBD5E1"); strokeWidth = 1f }
            for (attempt in attempts.take(12)) {
                val pct = if (attempt.total == 0) 0 else (attempt.score * 100) / attempt.total
                val rowText = "${attempt.quizTitle} (${attempt.difficulty}) — ${PersianUtils.formatNumber(attempt.score)}/${PersianUtils.formatNumber(attempt.total)} (${PersianUtils.formatPercent(pct)})"
                canvas.drawText(rowText, width - 36f, y, bodyPaint)
                canvas.drawText(PersianUtils.formatJalaliDate(attempt.timestamp), 160f, y, bodyPaint)
                y += 10f
                canvas.drawLine(36f, y, width - 36f, y, linePaint)
                y += 24f
                if (y > height - 80f) break
            }
        }

        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.typeface = typeface
            color = Color.parseColor("#64748B")
            textSize = 11f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(
            "این کارنامه به‌صورت کاملاً آفلاین توسط اپلیکیشن آموزشی Hardware Lab تولید شده است.",
            width / 2f,
            height - 32f,
            footerPaint
        )

        pdf.finishPage(page)
        val file = File(exportsDir(context), "report_profile_${profile.id}_${System.currentTimeMillis()}.pdf")
        FileOutputStream(file).use { pdf.writeTo(it) }
        pdf.close()
        return file
    }

    fun openPdfExternally(context: Context, file: File): Boolean {
        return try {
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(Intent.createChooser(intent, "مشاهده فایل PDF"))
            true
        } catch (_: Exception) {
            false
        }
    }
}
