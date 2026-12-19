package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Troubleshoot
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.CurriculumContent
import com.example.data.content.LabsAndGamesContent
import com.example.data.local.CertificateEntity
import com.example.data.local.EarnedAchievementEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.StudentProfileEntity
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.LabCard
import com.example.ui.components.NeonButton
import com.example.ui.components.ScreenHeader
import com.example.ui.components.SectionHeading
import com.example.ui.components.TechPill
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.DeepBlack
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.SubtleCyan
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.utils.PdfGenerator
import com.example.utils.PersianUtils
import java.io.File

private fun achievementIcon(key: String): ImageVector = when (key) {
    "book" -> Icons.AutoMirrored.Filled.MenuBook
    "memory" -> Icons.Default.Memory
    "speed" -> Icons.Default.Speed
    "build" -> Icons.Default.Build
    "troubleshoot" -> Icons.Default.Troubleshoot
    "quiz" -> Icons.Default.Quiz
    "game" -> Icons.Default.SportsEsports
    "school" -> Icons.Default.School
    else -> Icons.Default.EmojiEvents
}

@Composable
fun AchievementsCertificatesScreen(
    profile: StudentProfileEntity?,
    lessonProgress: List<LessonProgressEntity>,
    earnedAchievements: List<EarnedAchievementEntity>,
    certificates: List<CertificateEntity>,
    onBack: () -> Unit,
    onIssueCertificate: (title: String, description: String) -> Unit
) {
    val context = LocalContext.current
    val earnedSet = remember(earnedAchievements) { earnedAchievements.map { it.achievementId }.toSet() }
    val completedLessonIds = remember(lessonProgress) { lessonProgress.filter { it.completed }.map { it.lessonId }.toSet() }
    val mbDone = CurriculumContent.getLessonsByChapter(1).all { it.id in completedLessonIds }
    val cpuDone = CurriculumContent.getLessonsByChapter(2).all { it.id in completedLessonIds }
    val allDone = mbDone && cpuDone

    Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
        ScreenHeader(
            title = "دستاوردها و گواهینامه‌ها",
            subtitle = "نشان‌های کسب‌شده و صدور PDF چاپی آفلاین",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SectionHeading(
                    title = "گواهینامه‌های قابل صدور",
                    subtitle = "پس از دستیابی به هر هدف، گواهینامه PDF با نام شما صادر می‌شود",
                    accent = AmberWarning
                )
            }

            item {
                CertEligibilityCard(
                    title = "گواهینامه آشنایی با Hardware Lab",
                    description = "تکمیل حداقل یک درس یا شروع فعالیت عملی در آزمایشگاه آفلاین سخت‌افزار.",
                    eligible = completedLessonIds.isNotEmpty() || (profile?.xp ?: 0) >= 40,
                    buttonText = "صدور گواهینامه مقدماتی (PDF)",
                    onIssue = {
                        onIssueCertificate(
                            "گواهینامه مقدماتی شناخت سخت‌افزار",
                            "با موفقیت فعالیت‌های اولیه آموزشی در آزمایشگاه آفلاین Hardware Lab را به پایان رسانده است."
                        )
                    }
                )
            }

            item {
                CertEligibilityCard(
                    title = "گواهینامه تخصص مادربرد",
                    description = "اتمام کامل تمام ۶ مبحث فصل اول (مادربرد).",
                    eligible = mbDone,
                    buttonText = "صدور گواهینامه مادربرد (PDF)",
                    onIssue = {
                        onIssueCertificate(
                            "گواهینامه تخصص مادربرد (Motherboard)",
                            "تمام مباحث فرم فاکتور، چیپست، سوکت پردازنده، بانک حافظه، اسلات‌های توسعه و درگاه‌های ورودی/خروجی را با موفقیت گذرانده است."
                        )
                    }
                )
            }

            item {
                CertEligibilityCard(
                    title = "گواهینامه جامع مادربرد و پردازنده",
                    description = "اتمام تمام ۱۱ درس رسمی دو فصل مادربرد و پردازنده.",
                    eligible = allDone,
                    buttonText = "صدور گواهینامه جامع (PDF)",
                    onIssue = {
                        onIssueCertificate(
                            "گواهینامه جامع آزمایشگاه سخت‌افزار",
                            "تمام ۱۱ درس رسمی فصل‌های مادربرد و پردازنده را با موفقیت کامل در محیط آفلاین Hardware Lab به پایان رسانده است."
                        )
                    }
                )
            }

            // Issued Certificates
            item {
                SectionHeading(
                    title = "گواهینامه‌های صادرشده (${PersianUtils.formatNumber(certificates.size)})",
                    accent = ElectricBlue
                )
            }

            if (certificates.isEmpty()) {
                item {
                    EmptyStatePanel(
                        icon = Icons.Default.WorkspacePremium,
                        title = "هنوز گواهینامه‌ای صادر نشده",
                        message = "با تکمیل دروس، دکمه صدور گواهینامه PDF را بزنید."
                    )
                }
            } else {
                items(certificates, key = { "cert_${it.id}" }) { cert ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(Brush.linearGradient(listOf(NeonPurple.copy(alpha = 0.22f), ElectricBlue.copy(alpha = 0.14f))))
                            .border(BorderStroke(1.5.dp, NeonPurple.copy(alpha = 0.7f)), RoundedCornerShape(20.dp))
                            .padding(16.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(cert.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                TechPill(PersianUtils.ltr(cert.certCode), SubtleCyan, mono = true)
                            }
                            Text("نام هنرجو: ${cert.studentName}", style = MaterialTheme.typography.bodyMedium, color = SubtleCyan)
                            Text("تاریخ صدور: ${PersianUtils.formatJalaliDate(cert.issuedAt)}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            Spacer(Modifier.height(6.dp))
                            NeonButton(
                                text = "مشاهده و چاپ فایل PDF",
                                icon = Icons.Default.PictureAsPdf,
                                accent = ElectricBlue,
                                onClick = {
                                    val file = File(cert.filePath)
                                    if (!file.exists()) {
                                        android.widget.Toast.makeText(
                                            context,
                                            "فایل PDF یافت نشد. لطفاً دوباره گواهینامه صادر کنید.",
                                            android.widget.Toast.LENGTH_SHORT
                                        ).show()
                                    } else if (!PdfGenerator.openPdfExternally(context, file)) {
                                        android.widget.Toast.makeText(
                                            context,
                                            "اپلیکیشن نمایش PDF روی این دستگاه یافت نشد. فایل در حافظه داخلی ذخیره شده است.",
                                            android.widget.Toast.LENGTH_LONG
                                        ).show()
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }

            // Achievements Grid
            item {
                SectionHeading(
                    title = "نشان‌ها و دستاوردها (${PersianUtils.formatNumber(earnedSet.size)}/${PersianUtils.formatNumber(LabsAndGamesContent.achievements.size)})",
                    accent = NeonPurple
                )
            }

            items(LabsAndGamesContent.achievements, key = { it.id }) { ach ->
                val unlocked = ach.id in earnedSet
                LabCard(
                    highlighted = unlocked,
                    accentColor = if (unlocked) AmberWarning else SurfaceStroke
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background((if (unlocked) AmberWarning else SurfaceStroke).copy(alpha = 0.22f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                if (unlocked) achievementIcon(ach.iconKey) else Icons.Default.Lock,
                                contentDescription = ach.titleFa,
                                tint = if (unlocked) AmberWarning else TextSecondary
                            )
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                PersianUtils.biLabel(ach.titleFa, ach.titleEn),
                                style = MaterialTheme.typography.titleMedium,
                                color = if (unlocked) TextPrimary else TextSecondary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(ach.description, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        TechPill(
                            if (unlocked) "باز شد ✓" else ach.targetLabel,
                            if (unlocked) EmeraldSuccess else TextSecondary
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun CertEligibilityCard(
    title: String,
    description: String,
    eligible: Boolean,
    buttonText: String,
    onIssue: () -> Unit
) {
    LabCard(
        highlighted = eligible,
        accentColor = if (eligible) EmeraldSuccess else SurfaceStroke
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            TechPill(if (eligible) "واجد شرایط" else "در انتظار", if (eligible) EmeraldSuccess else AmberWarning)
        }
        Spacer(Modifier.height(4.dp))
        Text(description, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        Spacer(Modifier.height(10.dp))
        NeonButton(
            text = buttonText,
            icon = Icons.Default.WorkspacePremium,
            accent = if (eligible) AmberWarning else SurfaceStroke,
            enabled = eligible,
            testTag = "issue_cert_btn",
            onClick = onIssue,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
