package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Troubleshoot
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.CurriculumContent
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.ui.components.LabCard
import com.example.ui.components.OfflineBadge
import com.example.ui.components.ProgressRing
import com.example.ui.components.SectionHeading
import com.example.ui.components.TechPill
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.AvatarPalette
import com.example.ui.theme.CharcoalElevated
import com.example.ui.theme.DeepBlack
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.NeonPurpleBright
import com.example.ui.theme.RoseError
import com.example.ui.theme.SubtleCyan
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.utils.PersianUtils

private data class DashboardModule(
    val route: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val accent: Color,
    val tag: String
)

@Composable
fun HomeDashboardScreen(
    profile: StudentProfileEntity?,
    lessonProgress: List<LessonProgressEntity>,
    quizAttempts: List<QuizAttemptEntity>,
    assignments: List<TeacherAssignmentEntity>,
    earnedAchievementsCount: Int,
    onNavigate: (String) -> Unit,
    onToggleAssignment: (Int, Boolean) -> Unit
) {
    val totalLessons = CurriculumContent.lessons.size
    val completedLessons = lessonProgress.count { it.completed }
    val lessonFraction = if (totalLessons == 0) 0f else completedLessons.toFloat() / totalLessons
    val xp = profile?.xp ?: 0
    val level = PersianUtils.levelFromXp(xp)
    val avgQuiz = if (quizAttempts.isEmpty()) 0 else {
        quizAttempts.map { if (it.total == 0) 0 else (it.score * 100) / it.total }.average().toInt()
    }
    val avatarColor = AvatarPalette[(profile?.avatarColorIndex ?: 0) % AvatarPalette.size]

    val modules = listOf(
        DashboardModule("lessons", "آموزش سخت‌افزار", "مادربرد و پردازنده", Icons.AutoMirrored.Filled.MenuBook, NeonPurple, "۱۱ درس"),
        DashboardModule("lab3d", "آزمایشگاه سه‌بعدی", "کیس، انفجار و چرخش", Icons.Default.ViewInAr, ElectricBlue, "۳ بعدی"),
        DashboardModule("assembly", "مونتاژ مجازی", "اسمبل ۸ مرحله‌ای", Icons.Default.Build, SubtleCyan, "اعتبارسنجی"),
        DashboardModule("troubleshooting", "شبیه‌ساز عیب‌یابی", "۶ سناریوی واقعی", Icons.Default.Troubleshoot, RoseError, "خطایابی"),
        DashboardModule("games", "بازی‌های آموزشی", "۵ بازی آفلاین", Icons.Default.SportsEsports, AmberWarning, "سرگرمی"),
        DashboardModule("quizzes", "آزمون‌ها", "تستی، ص/غ، تشریحی", Icons.Default.Quiz, EmeraldSuccess, "بانک سوال"),
        DashboardModule("glossary", "واژه‌نامه تخصصی", "فارسی ↔ انگلیسی", Icons.AutoMirrored.Filled.Assignment, SubtleCyan, "۳۶ اصطلاح"),
        DashboardModule("qa", "پرسش و پاسخ آفلاین", "پایگاه دانش محلی", Icons.Default.HelpOutline, NeonPurpleBright, "آفلاین"),
        DashboardModule("media", "آموزش‌های تصویری", "راهنمای اسلایدی", Icons.Default.PlayCircleOutline, ElectricBlue, "گام‌به‌گام"),
        DashboardModule("progress", "پیشرفت تحصیلی", "نمودار و کارنامه PDF", Icons.Default.ShowChart, EmeraldSuccess, "گزارش"),
        DashboardModule("achievements", "دستاورد و گواهینامه", "نشان‌ها و PDF چاپی", Icons.Default.EmojiEvents, AmberWarning, "${PersianUtils.formatNumber(earnedAchievementsCount)} نشان"),
        DashboardModule("teacher", "پنل هنرآموز", "مدیریت با رمز PIN", Icons.Default.AdminPanelSettings, RoseError, "آفلاین"),
        DashboardModule("settings", "تنظیمات و پروفایل", "پروفایل، فونت و حریم‌خصوصی", Icons.Default.Settings, TextSecondary, "محلی")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepBlack),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Top Brand Bar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Brush.linearGradient(listOf(NeonPurple, ElectricBlue))),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = "Hardware Lab",
                            tint = DeepBlack,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = PersianUtils.ltr("Hardware Lab"),
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "آزمایشگاه آموزش سخت‌افزار کامپیوتر",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }
                OfflineBadge()
            }
        }

        // Hero Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(176.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .border(
                        BorderStroke(
                            1.2.dp,
                            Brush.linearGradient(listOf(NeonPurple.copy(alpha = 0.7f), ElectricBlue.copy(alpha = 0.7f)))
                        ),
                        RoundedCornerShape(24.dp)
                    )
                    .clickable { onNavigate("lab3d") }
                    .testTag("hero_lab_banner")
            ) {
                Image(
                    painter = painterResource(R.drawable.img_hero_lab),
                    contentDescription = "آزمایشگاه سخت‌افزار سه‌بعدی",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.Transparent,
                                    DeepBlack.copy(alpha = 0.55f),
                                    DeepBlack.copy(alpha = 0.94f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    TechPill("آزمایشگاه تعاملی سه‌بعدی", SubtleCyan)
                    Text(
                        text = "ورود به آزمایشگاه سخت‌افزار",
                        style = MaterialTheme.typography.headlineSmall,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "چرخش، باز کردن درِ کیس، جداسازی قطعات و شناخت دقیق اجزا بدون اینترنت",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Active Profile & XP Progress Card
        item {
            LabCard(
                highlighted = true,
                accentColor = NeonPurple,
                onClick = { onNavigate("progress") },
                modifier = Modifier.testTag("profile_summary_card")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(avatarColor.copy(alpha = 0.22f))
                            .border(2.dp, avatarColor, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = profile?.name?.take(1) ?: "م",
                            style = MaterialTheme.typography.titleLarge,
                            color = avatarColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = profile?.name ?: "کاربر مهمان",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "سطح ${PersianUtils.formatNumber(level)} • ${PersianUtils.levelTitle(level)} • ${PersianUtils.formatNumber(xp)} XP",
                            style = MaterialTheme.typography.bodySmall,
                            color = SubtleCyan
                        )
                        Spacer(Modifier.height(2.dp))
                        LinearProgressIndicator(
                            progress = { PersianUtils.xpProgressInLevel(xp) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = NeonPurple,
                            trackColor = CharcoalElevated
                        )
                    }
                    ProgressRing(
                        progress = lessonFraction,
                        size = 58.dp,
                        strokeWidth = 6.dp,
                        centerText = PersianUtils.formatPercent((lessonFraction * 100).toInt())
                    )
                }

                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MiniStatTile(
                        label = "دروس",
                        value = "${PersianUtils.formatNumber(completedLessons)}/${PersianUtils.formatNumber(totalLessons)}",
                        color = NeonPurpleBright,
                        modifier = Modifier.weight(1f)
                    )
                    MiniStatTile(
                        label = "میانگین آزمون",
                        value = PersianUtils.formatPercent(avgQuiz),
                        color = EmeraldSuccess,
                        modifier = Modifier.weight(1f)
                    )
                    MiniStatTile(
                        label = "مونتاژ موفق",
                        value = PersianUtils.formatNumber(profile?.completedAssemblies ?: 0),
                        color = ElectricBlue,
                        modifier = Modifier.weight(1f)
                    )
                    MiniStatTile(
                        label = "هدف روزانه",
                        value = "${PersianUtils.formatNumber(profile?.dailyGoalMinutes ?: 20)} د",
                        color = SubtleCyan,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Teacher Assigned Tasks (if any)
        val pendingAssignments = assignments.filter { !it.completed }
        if (pendingAssignments.isNotEmpty()) {
            item {
                SectionHeading(
                    title = "تکالیف محلی هنرآموز",
                    subtitle = "${PersianUtils.formatNumber(pendingAssignments.size)} فعالیت در انتظار انجام",
                    accent = AmberWarning
                )
            }
            items(pendingAssignments.take(3), key = { "assign_${it.id}" }) { task ->
                LabCard(
                    accentColor = AmberWarning,
                    onClick = { onNavigate(task.targetRoute) },
                    contentPadding = PaddingValues(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clickable { onToggleAssignment(task.id, true) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (task.completed) Icons.Default.CheckCircle else Icons.Outlined.Circle,
                                contentDescription = "علامت‌گذاری انجام تکلیف",
                                tint = if (task.completed) EmeraldSuccess else AmberWarning,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(task.title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                            if (task.note.isNotBlank()) {
                                Text(task.note, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                        TechPill("انجام", AmberWarning)
                    }
                }
            }
        }

        // All Modules Heading
        item {
            SectionHeading(
                title = "بخش‌های آموزشی و آزمایشگاهی",
                subtitle = "تمام امکانات ۱۰۰٪ آفلاین روی دستگاه اجرا می‌شوند",
                accent = ElectricBlue
            )
        }

        // Two-column responsive module grid
        val rows = modules.chunked(2)
        items(rows) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (item in pair) {
                    LabCard(
                        modifier = Modifier
                            .weight(1f)
                            .height(132.dp)
                            .testTag("home_module_${item.route}"),
                        accentColor = item.accent,
                        highlighted = item.route == "lessons" || item.route == "lab3d",
                        onClick = { onNavigate(item.route) },
                        contentPadding = PaddingValues(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(item.accent.copy(alpha = 0.16f))
                                    .border(1.dp, item.accent.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.title,
                                    tint = item.accent,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            TechPill(item.tag, item.accent)
                        }
                        Spacer(Modifier.weight(1f))
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = item.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                if (pair.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }

        item { Spacer(Modifier.height(18.dp)) }
    }
}

@Composable
private fun MiniStatTile(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = color.copy(alpha = 0.10f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.labelLarge, color = color, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary, maxLines = 1)
        }
    }
}
