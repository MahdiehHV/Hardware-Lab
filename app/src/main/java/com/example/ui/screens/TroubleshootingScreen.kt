package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Troubleshoot
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.LabsAndGamesContent
import com.example.data.model.TroubleshootingScenario
import com.example.ui.components.LabCard
import com.example.ui.components.NeonButton
import com.example.ui.components.ScreenHeader
import com.example.ui.components.TechPill
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.DeepBlack
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.RoseError
import com.example.ui.theme.SubtleCyan
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun TroubleshootingScreen(
    persistedSolvedTitles: Set<String> = emptySet(),
    onBack: () -> Unit,
    onScenarioSolved: (String) -> Unit
) {
    var activeScenario by remember { mutableStateOf<TroubleshootingScenario?>(null) }
    val sessionSolvedIds = remember { mutableStateListOf<String>() }

    BackHandler(enabled = activeScenario != null) {
        activeScenario = null
    }

    val scenario = activeScenario
    if (scenario != null) {
        var selectedOption by remember(scenario.id) { mutableIntStateOf(-1) }
        var checked by remember(scenario.id) { mutableStateOf(false) }
        var showClues by remember(scenario.id) { mutableStateOf(true) }
        val isCorrect = checked && selectedOption == scenario.correctOptionIndex

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DeepBlack)
        ) {
            ScreenHeader(
                title = "شبیه‌ساز عیب‌یابی",
                subtitle = scenario.title,
                onBack = { activeScenario = null }
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    LabCard(highlighted = true, accentColor = RoseError) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            TechPill(scenario.difficulty.titleFa, RoseError)
                            TechPill("پرونده فعال", NeonPurple)
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("علائم گزارش‌شده:", style = MaterialTheme.typography.titleSmall, color = RoseError)
                        Text(scenario.symptom, style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            scenario.indicators.forEach { ind ->
                                TechPill(ind, AmberWarning)
                            }
                        }
                    }
                }

                item {
                    LabCard(accentColor = SubtleCyan, onClick = { showClues = !showClues }) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Default.Lightbulb, contentDescription = null, tint = SubtleCyan)
                                Text("سرنخ‌های بازرسی فنی", style = MaterialTheme.typography.titleMedium, color = SubtleCyan)
                            }
                            Text(if (showClues) "بستن" else "نمایش", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        }
                        AnimatedVisibility(visible = showClues) {
                            Column(modifier = Modifier.padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                scenario.clues.forEach { clue ->
                                    Text("• $clue", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                                }
                            }
                        }
                    }
                }

                item {
                    Text("بهترین اقدام عیب‌یابی و تعمیر را انتخاب کنید:", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                }

                items(scenario.options.withIndex().toList()) { (idx, opt) ->
                    val selected = selectedOption == idx
                    val borderCol = when {
                        checked && idx == scenario.correctOptionIndex -> EmeraldSuccess
                        checked && selected && idx != scenario.correctOptionIndex -> RoseError
                        selected -> NeonPurple
                        else -> SurfaceStroke
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !checked) { selectedOption = idx },
                        shape = RoundedCornerShape(14.dp),
                        color = borderCol.copy(alpha = if (selected || (checked && idx == scenario.correctOptionIndex)) 0.16f else 0.04f),
                        border = BorderStroke(1.2.dp, borderCol)
                    ) {
                        Text(opt, style = MaterialTheme.typography.bodyMedium, color = TextPrimary, modifier = Modifier.padding(14.dp))
                    }
                }

                item {
                    NeonButton(
                        text = if (checked) "بازگشت به لیست پرونده‌ها" else "تأیید و اجرای راه‌حل",
                        accent = if (checked) ElectricBlue else NeonPurple,
                        enabled = selectedOption != -1,
                        testTag = "submit_troubleshoot_btn",
                        onClick = {
                            if (checked) {
                                activeScenario = null
                            } else {
                                checked = true
                                if (selectedOption == scenario.correctOptionIndex && scenario.id !in sessionSolvedIds) {
                                    sessionSolvedIds += scenario.id
                                    if (scenario.title !in persistedSolvedTitles) {
                                        onScenarioSolved(scenario.title)
                                    }
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                if (checked) {
                    item {
                        LabCard(highlighted = true, accentColor = if (isCorrect) EmeraldSuccess else RoseError) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(
                                    if (isCorrect) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
                                    contentDescription = null,
                                    tint = if (isCorrect) EmeraldSuccess else RoseError
                                )
                                Text(
                                    if (isCorrect) "تشخیص دقیق و صحیح!" else "تشخیص نادرست بود",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (isCorrect) EmeraldSuccess else RoseError,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Text("تحلیل فنی: ${scenario.technicalReason}", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                            Spacer(Modifier.height(6.dp))
                            Text("پیشگیری: ${scenario.preventionTip}", style = MaterialTheme.typography.bodySmall, color = SubtleCyan)
                        }
                    }
                }
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DeepBlack)
        ) {
            ScreenHeader(
                title = "شبیه‌ساز عیب‌یابی",
                subtitle = "تمرین تشخیص خطاهای رایج سخت‌افزاری",
                onBack = onBack
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AmberWarning.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, AmberWarning.copy(alpha = 0.35f))
                    ) {
                        Text(
                            "هشدار آموزشی: شبیه‌سازی نرم‌افزاری جایگزین ابزارهای تست واقعی (مانند مولتی‌متر، تستر پاور و بررسی فیزیکی) نیست.",
                            style = MaterialTheme.typography.bodySmall,
                            color = AmberWarning,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
                items(LabsAndGamesContent.troubleshootingScenarios, key = { it.id }) { item ->
                    val solved = item.id in sessionSolvedIds || item.title in persistedSolvedTitles
                    LabCard(
                        highlighted = solved,
                        accentColor = if (solved) EmeraldSuccess else RoseError,
                        onClick = { activeScenario = item },
                        modifier = Modifier.testTag("ts_card_${item.id}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                if (solved) Icons.Default.CheckCircle else Icons.Default.Troubleshoot,
                                contentDescription = null,
                                tint = if (solved) EmeraldSuccess else RoseError,
                                modifier = Modifier.size(28.dp)
                            )
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(item.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    TechPill(item.difficulty.titleFa, RoseError)
                                    if (solved) TechPill("حل شده ✓", EmeraldSuccess)
                                }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}
