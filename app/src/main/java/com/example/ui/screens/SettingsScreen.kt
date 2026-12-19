package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.local.AppPreferences
import com.example.data.local.StudentProfileEntity
import com.example.ui.components.LabCard
import com.example.ui.components.NeonButton
import com.example.ui.components.ScreenHeader
import com.example.ui.components.SectionHeading
import com.example.ui.components.TechPill
import com.example.ui.theme.AvatarPalette
import com.example.ui.theme.DeepBlack
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.RoseError
import com.example.ui.theme.SubtleCyan
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.utils.PersianUtils

@Composable
fun SettingsScreen(
    preferences: AppPreferences,
    activeProfile: StudentProfileEntity?,
    allProfiles: List<StudentProfileEntity>,
    onBack: () -> Unit,
    onSwitchProfile: (Int) -> Unit,
    onCreateProfile: (String, String) -> Unit,
    onDeleteProfile: (Int) -> Unit,
    onUpdateFontScale: (Float) -> Unit,
    onUpdateGlow: (Boolean) -> Unit,
    onUpdateHaptics: (Boolean) -> Unit,
    onUpdateDailyGoal: (Int) -> Unit,
    onChangeTeacherPin: (String, String) -> Boolean,
    onResetProgress: () -> Unit
) {
    var newName by remember { mutableStateOf("") }
    var newGroup by remember { mutableStateOf("") }
    var oldPin by remember { mutableStateOf("") }
    var newPin by remember { mutableStateOf("") }
    var showResetConfirm by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
        ScreenHeader(
            title = "تنظیمات و پروفایل‌ها",
            subtitle = "مدیریت آفلاین، ظاهر و امنیت محلی",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Offline Privacy Audit Card
            item {
                LabCard(highlighted = true, accentColor = EmeraldSuccess) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Default.Security, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(28.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("حریم خصوصی و عملکرد ۱۰۰٪ آفلاین", style = MaterialTheme.typography.titleMedium, color = EmeraldSuccess, fontWeight = FontWeight.Bold)
                            Text("مجوز اینترنت (INTERNET) در مانیفست حذف شده است. هیچ داده‌ای از دستگاه خارج نمی‌شود.", style = MaterialTheme.typography.bodySmall, color = TextPrimary)
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        TechPill("بدون تبلیغات", EmeraldSuccess)
                        TechPill("بدون ابر", SubtleCyan)
                        TechPill("پایگاه‌داده Room", ElectricBlue)
                    }
                }
            }

            // Profiles Section
            item {
                SectionHeading("پروفایل‌های محلی روی دستگاه", "حالت مهمان و چندپروفایلی پشتیبانی می‌شود", NeonPurple)
            }
            items(allProfiles, key = { it.id }) { p ->
                val active = p.id == activeProfile?.id
                val col = AvatarPalette[p.avatarColorIndex % AvatarPalette.size]
                LabCard(
                    highlighted = active,
                    accentColor = if (active) NeonPurple else ElectricBlue,
                    onClick = { onSwitchProfile(p.id) },
                    contentPadding = PaddingValues(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier.size(40.dp).clip(CircleShape).background(col.copy(alpha = 0.22f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(p.name.take(1), color = col, fontWeight = FontWeight.Bold)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(p.name, style = MaterialTheme.typography.titleSmall, color = TextPrimary, fontWeight = FontWeight.Bold)
                            Text("${p.gradeOrGroup} • ${PersianUtils.formatNumber(p.xp)} XP", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        if (active) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "فعال", tint = EmeraldSuccess)
                        } else if (allProfiles.size > 1) {
                            IconButton(onClick = { onDeleteProfile(p.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "حذف پروفایل", tint = RoseError)
                            }
                        }
                    }
                }
            }

            item {
                LabCard(accentColor = ElectricBlue) {
                    Text("افزودن پروفایل جدید", style = MaterialTheme.typography.titleSmall, color = ElectricBlue)
                    Spacer(Modifier.height(6.dp))
                    OutlinedTextField(value = newName, onValueChange = { newName = it }, label = { Text("نام دانش‌آموز") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(6.dp))
                    OutlinedTextField(value = newGroup, onValueChange = { newGroup = it }, label = { Text("رشته / پایه") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(8.dp))
                    NeonButton(
                        text = "ایجاد و فعال‌سازی پروفایل",
                        icon = Icons.Default.Add,
                        accent = ElectricBlue,
                        onClick = {
                            if (newName.isNotBlank()) {
                                onCreateProfile(newName, newGroup)
                                newName = ""
                                newGroup = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Appearance & Learning Preferences
            item {
                LabCard(accentColor = SubtleCyan) {
                    SectionHeading("تنظیمات نمایش و یادگیری", accent = SubtleCyan)
                    Spacer(Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("اندازه قلم فارسی", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                        Text(PersianUtils.formatPercent((preferences.fontScale * 100).toInt()), style = MaterialTheme.typography.labelMedium, color = SubtleCyan)
                    }
                    Slider(
                        value = preferences.fontScale,
                        onValueChange = onUpdateFontScale,
                        valueRange = 0.85f..1.25f,
                        colors = SliderDefaults.colors(thumbColor = SubtleCyan, activeTrackColor = SubtleCyan)
                    )
                    Spacer(Modifier.height(6.dp))
                    val goal = activeProfile?.dailyGoalMinutes ?: 20
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("هدف مطالعه روزانه", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                        Text("${PersianUtils.formatNumber(goal)} دقیقه", style = MaterialTheme.typography.labelMedium, color = NeonPurple)
                    }
                    Slider(
                        value = goal.toFloat(),
                        onValueChange = { onUpdateDailyGoal(it.toInt()) },
                        valueRange = 5f..60f,
                        steps = 10,
                        colors = SliderDefaults.colors(thumbColor = NeonPurple, activeTrackColor = NeonPurple)
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("افکت نور نئونی روی کارت‌ها", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                        Switch(
                            checked = preferences.glowEffectsEnabled,
                            onCheckedChange = onUpdateGlow,
                            colors = SwitchDefaults.colors(checkedThumbColor = DeepBlack, checkedTrackColor = NeonPurple)
                        )
                    }
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("بازخورد لمسی تعاملی", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                        Switch(
                            checked = preferences.hapticsEnabled,
                            onCheckedChange = onUpdateHaptics,
                            colors = SwitchDefaults.colors(checkedThumbColor = DeepBlack, checkedTrackColor = ElectricBlue)
                        )
                    }
                }
            }

            // Teacher PIN Change
            item {
                LabCard(accentColor = RoseError) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Lock, contentDescription = null, tint = RoseError)
                        Text("تغییر رمز پنل هنرآموز", style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = oldPin,
                        onValueChange = { oldPin = it.filter { ch -> ch.isDigit() }.take(8) },
                        label = { Text("رمز فعلی (پیش‌فرض: 1234)") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(6.dp))
                    OutlinedTextField(
                        value = newPin,
                        onValueChange = { newPin = it.filter { ch -> ch.isDigit() }.take(8) },
                        label = { Text("رمز جدید (حداقل ۴ رقم)") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))
                    NeonButton(
                        text = "ذخیره رمز جدید",
                        accent = RoseError,
                        onClick = {
                            if (onChangeTeacherPin(oldPin, newPin)) {
                                oldPin = ""
                                newPin = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Reset progress
            item {
                LabCard(accentColor = RoseError) {
                    Text("بازنشانی پیشرفت پروفایل فعال", style = MaterialTheme.typography.titleSmall, color = RoseError)
                    Spacer(Modifier.height(6.dp))
                    NeonButton(
                        text = "پاک‌کردن امتیاز و سوابق «${activeProfile?.name ?: "مهمان"}»",
                        icon = Icons.Default.Refresh,
                        accent = RoseError,
                        onClick = { showResetConfirm = true },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text("تأیید بازنشانی") },
            text = { Text("تمام دروس تکمیل‌شده، نتایج آزمون، گواهینامه‌ها و امتیاز پروفایل فعال پاک می‌شود. آیا مطمئن هستید؟") },
            confirmButton = {
                TextButton(onClick = { showResetConfirm = false; onResetProgress() }) {
                    Text("بله، بازنشانی شود", color = RoseError)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text("انصراف", color = TextSecondary)
                }
            }
        )
    }
}
