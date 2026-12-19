package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.CurriculumContent
import com.example.data.local.ActivityLogEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentProfileEntity
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.LabCard
import com.example.ui.components.NeonButton
import com.example.ui.components.ProgressRing
import com.example.ui.components.ScreenHeader
import com.example.ui.components.SectionHeading
import com.example.ui.components.TechPill
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.CharcoalElevated
import com.example.ui.theme.DeepBlack
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.SubtleCyan
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.utils.PersianUtils

@Composable
fun ProgressScreen(
    profile: StudentProfileEntity?,
    allProfiles: List<StudentProfileEntity>,
    lessonProgress: List<LessonProgressEntity>,
    quizAttempts: List<QuizAttemptEntity>,
    activityLogs: List<ActivityLogEntity>,
    earnedAchievementsCount: Int,
    onBack: () -> Unit,
    onExportReportPdf: () -> Unit,
    onOpenLesson: (String) -> Unit
) {
    val completedIds = remember(lessonProgress) { lessonProgress.filter { it.completed }.map { it.lessonId }.toSet() }
    val mbLessons = remember { CurriculumContent.getLessonsByChapter(1) }
    val cpuLessons = remember { CurriculumContent.getLessonsByChapter(2) }
    val mbDone = mbLessons.count { it.id in completedIds }
    val cpuDone = cpuLessons.count { it.id in completedIds }
    val totalDone = mbDone + cpuDone
    val totalLessons = mbLessons.size + cpuLessons.size
    val overallPct = if (totalLessons == 0) 0 else (totalDone * 100) / totalLessons

    val avgQuiz = if (quizAttempts.isEmpty()) 0 else {
        quizAttempts.map { if (it.total == 0) 0 else (it.score * 100) / it.total }.average().toInt()
    }
    val localRanking = remember(allProfiles) { allProfiles.sortedByDescending { it.xp } }

    Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
        ScreenHeader(
            title = "پیشرفت تحصیلی و کارنامه",
            subtitle = "آمار محلی ذخیره‌شده روی دستگاه",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Overview Card
            item {
                LabCard(highlighted = true, accentColor = NeonPurple) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        ProgressRing(
                            progress = if (totalLessons == 0) 0f else totalDone.toFloat() / totalLessons,
                            size = 80.dp,
                            strokeWidth = 8.dp,
                            centerText = PersianUtils.formatPercent(overallPct)
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(profile?.name ?: "کاربر مهمان", style = MaterialTheme.typography.titleLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
                            val lvl = PersianUtils.levelFromXp(profile?.xp ?: 0)
                            Text(
                                "سطح ${PersianUtils.formatNumber(lvl)} • ${PersianUtils.levelTitle(lvl)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = SubtleCyan
                            )
                            Text(
                                "${PersianUtils.formatNumber(profile?.xp ?: 0)} XP   •   میانگین آزمون: ${PersianUtils.formatPercent(avgQuiz)}",
                                style = MaterialTheme.typography.labelMedium,
                                color = EmeraldSuccess
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    NeonButton(
                        text = "خروجی کارنامه رسمی PDF (آفلاین)",
                        icon = Icons.Default.PictureAsPdf,
                        accent = ElectricBlue,
                        testTag = "export_report_pdf_btn",
                        onClick = onExportReportPdf,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Topic Mastery
            item {
                LabCard(accentColor = ElectricBlue) {
                    SectionHeading("تسلط بر سرفصل‌ها", accent = ElectricBlue)
                    Spacer(Modifier.height(10.dp))
                    MasteryRow("فصل اول: مادربرد", mbDone, mbLessons.size, ElectricBlue)
                    Spacer(Modifier.height(10.dp))
                    MasteryRow("فصل دوم: پردازنده", cpuDone, cpuLessons.size, SubtleCyan)
                    Spacer(Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TechPill("مونتاژ موفق: ${PersianUtils.formatNumber(profile?.completedAssemblies ?: 0)}", NeonPurple)
                        TechPill("عیب‌یابی: ${PersianUtils.formatNumber(profile?.solvedTroubleshooting ?: 0)}", EmeraldSuccess)
                        TechPill("نشان‌ها: ${PersianUtils.formatNumber(earnedAchievementsCount)}", AmberWarning)
                    }
                }
            }

            // Quiz Performance Bar Chart (Custom Canvas)
            item {
                LabCard(accentColor = EmeraldSuccess) {
                    SectionHeading("نمودار عملکرد آزمون‌های اخیر", accent = EmeraldSuccess)
                    Spacer(Modifier.height(10.dp))
                    if (quizAttempts.isEmpty()) {
                        Text("پس از انجام حداقل یک آزمون، نمودار نمرات شما اینجا ترسیم می‌شود.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    } else {
                        val recent = quizAttempts.take(8).reversed()
                        Canvas(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp)
                        ) {
                            val barCount = recent.size
                            val slotW = size.width / barCount
                            val barW = (slotW * 0.56f).coerceAtMost(48f)
                            val maxH = size.height - 16f

                            // Reference 50% & 80% dashed-like lines
                            drawLine(Color.White.copy(alpha = 0.1f), Offset(0f, maxH * 0.2f), Offset(size.width, maxH * 0.2f), strokeWidth = 1f)
                            drawLine(Color.White.copy(alpha = 0.1f), Offset(0f, maxH * 0.5f), Offset(size.width, maxH * 0.5f), strokeWidth = 1f)

                            recent.forEachIndexed { idx, att ->
                                val pct = if (att.total == 0) 0f else att.score.toFloat() / att.total
                                val bh = (pct * maxH).coerceAtLeast(8f)
                                val x = idx * slotW + (slotW - barW) / 2f
                                val y = size.height - bh
                                drawRoundRect(
                                    brush = Brush.verticalGradient(
                                        if (pct >= 0.7f) listOf(SubtleCyan, EmeraldSuccess)
                                        else listOf(NeonPurple, AmberWarning)
                                    ),
                                    topLeft = Offset(x, y),
                                    size = Size(barW, bh),
                                    cornerRadius = CornerRadius(8f, 8f)
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "میانگین کل: ${PersianUtils.formatPercent(avgQuiz)} (${PersianUtils.formatNumber(quizAttempts.size)} آزمون ثبت‌شده)",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }
            }

            // Local Device Leaderboard (Strictly offline same-device profiles!)
            if (localRanking.size > 1) {
                item {
                    LabCard(accentColor = AmberWarning) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = AmberWarning)
                            Text("رده‌بندی محلی پروفایل‌های این دستگاه", style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(8.dp))
                        localRanking.forEachIndexed { idx, p ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "${PersianUtils.formatNumber(idx + 1)}. ${p.name}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (p.id == profile?.id) SubtleCyan else TextPrimary,
                                    fontWeight = if (p.id == profile?.id) FontWeight.Bold else FontWeight.Normal
                                )
                                TechPill("${PersianUtils.formatNumber(p.xp)} XP", if (idx == 0) AmberWarning else ElectricBlue)
                            }
                        }
                    }
                }
            }

            // Completed / Incomplete Lessons Checklist
            item {
                SectionHeading("وضعیت تکمیل دروس", accent = NeonPurple)
            }
            items(CurriculumContent.lessons, key = { "prog_${it.id}" }) { lesson ->
                val done = lesson.id in completedIds
                LabCard(
                    accentColor = if (done) EmeraldSuccess else ElectricBlue,
                    onClick = { onOpenLesson(lesson.id) },
                    contentPadding = PaddingValues(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            if (done) Icons.Default.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                            contentDescription = null,
                            tint = if (done) EmeraldSuccess else TextSecondary
                        )
                        Text(lesson.titleFa, style = MaterialTheme.typography.bodyMedium, color = TextPrimary, modifier = Modifier.weight(1f))
                        TechPill(if (done) "تکمیل‌شده" else "باقیمانده", if (done) EmeraldSuccess else AmberWarning)
                    }
                }
            }

            // Activity History
            item {
                SectionHeading("تاریخچه اخیر فعالیت‌ها", accent = SubtleCyan)
            }
            if (activityLogs.isEmpty()) {
                item {
                    EmptyStatePanel(
                        icon = Icons.Default.History,
                        title = "فعالیتی ثبت نشده",
                        message = "با مطالعه دروس، حل بازی‌ها و شرکت در آزمون‌ها، گزارش اینجا پر می‌شود."
                    )
                }
            } else {
                items(activityLogs.take(12), key = { "log_${it.id}" }) { log ->
                    LabCard(contentPadding = PaddingValues(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(log.title, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                                Text(
                                    "${PersianUtils.formatJalaliDate(log.timestamp)} • ${PersianUtils.formatTime(log.timestamp)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary
                                )
                            }
                            if (log.points > 0) TechPill("+${PersianUtils.formatNumber(log.points)} XP", EmeraldSuccess)
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun MasteryRow(label: String, done: Int, total: Int, color: Color) {
    val pct = if (total == 0) 0f else done.toFloat() / total
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
            Text(
                "${PersianUtils.formatNumber(done)}/${PersianUtils.formatNumber(total)} (${PersianUtils.formatPercent((pct * 100).toInt())})",
                style = MaterialTheme.typography.labelMedium,
                color = color
            )
        }
        LinearProgressIndicator(
            progress = { pct },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = CharcoalElevated
        )
    }
}
