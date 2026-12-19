package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.CurriculumContent
import com.example.data.local.LessonProgressEntity
import com.example.data.model.Lesson
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.LabCard
import com.example.ui.components.NeonButton
import com.example.ui.components.ScreenHeader
import com.example.ui.components.SectionHeading
import com.example.ui.components.TechPill
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.CharcoalCard
import com.example.ui.theme.CharcoalElevated
import com.example.ui.theme.DeepBlack
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.RoseError
import com.example.ui.theme.SubtleCyan
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.utils.PersianUtils

@Composable
fun LessonsListScreen(
    lessonProgress: List<LessonProgressEntity>,
    onBack: () -> Unit,
    onOpenLesson: (String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedChapter by remember { mutableIntStateOf(0) } // 0 = all, 1 = MB, 2 = CPU
    val completedIds = remember(lessonProgress) { lessonProgress.filter { it.completed }.map { it.lessonId }.toSet() }

    val filteredLessons = remember(searchQuery, selectedChapter) {
        CurriculumContent.lessons.filter { lesson ->
            val chapMatch = selectedChapter == 0 || lesson.chapterNumber == selectedChapter
            val q = searchQuery.trim().lowercase()
            val qMatch = q.isEmpty() ||
                lesson.titleFa.lowercase().contains(q) ||
                lesson.titleEn.lowercase().contains(q) ||
                lesson.definition.lowercase().contains(q) ||
                lesson.summary.lowercase().contains(q)
            chapMatch && qMatch
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepBlack)
    ) {
        ScreenHeader(
            title = "آموزش سخت‌افزار",
            subtitle = "سرفصل رسمی: مادربرد و پردازنده (آفلاین)",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lesson_search_input"),
                    placeholder = { Text("جست‌وجوی آفلاین در دروس...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "جست‌وجو") },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "پاک کردن")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NeonPurple,
                        unfocusedBorderColor = SurfaceStroke,
                        focusedContainerColor = CharcoalCard,
                        unfocusedContainerColor = CharcoalCard,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )
            }

            // Chapter Filter Chips
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ChapterChip("همه فصول (۱۱)", selectedChapter == 0, NeonPurple, Modifier.weight(1f)) { selectedChapter = 0 }
                    ChapterChip("فصل ۱: مادربرد", selectedChapter == 1, ElectricBlue, Modifier.weight(1f)) { selectedChapter = 1 }
                    ChapterChip("فصل ۲: پردازنده", selectedChapter == 2, SubtleCyan, Modifier.weight(1f)) { selectedChapter = 2 }
                }
            }

            // Chapter summary cards when not searching
            if (searchQuery.isBlank() && selectedChapter == 0) {
                items(CurriculumContent.chapters, key = { "chap_${it.number}" }) { chapter ->
                    val chapLessons = CurriculumContent.getLessonsByChapter(chapter.number)
                    val done = chapLessons.count { it.id in completedIds }
                    val accent = if (chapter.number == 1) ElectricBlue else SubtleCyan
                    LabCard(
                        highlighted = true,
                        accentColor = accent,
                        onClick = { selectedChapter = chapter.number },
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(104.dp)
                        ) {
                            Image(
                                painter = painterResource(chapter.coverRes),
                                contentDescription = chapter.titleFa,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(DeepBlack.copy(alpha = 0.94f), DeepBlack.copy(alpha = 0.55f))
                                        )
                                    )
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(accent.copy(alpha = 0.22f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        if (chapter.number == 1) Icons.Default.Memory else Icons.Default.Speed,
                                        contentDescription = null,
                                        tint = accent
                                    )
                                }
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        "${chapter.titleFa} (${PersianUtils.ltr(chapter.titleEn)})",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = TextPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        "${PersianUtils.formatNumber(done)} از ${PersianUtils.formatNumber(chapLessons.size)} درس تکمیل شده",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = accent
                                    )
                                    LinearProgressIndicator(
                                        progress = { if (chapLessons.isEmpty()) 0f else done.toFloat() / chapLessons.size },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(5.dp)
                                            .clip(RoundedCornerShape(3.dp)),
                                        color = accent,
                                        trackColor = CharcoalElevated
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (filteredLessons.isEmpty()) {
                item {
                    EmptyStatePanel(
                        icon = Icons.Default.Search,
                        title = "درسی یافت نشد",
                        message = "عبارت جست‌وجو یا فیلتر فصل را تغییر دهید."
                    )
                }
            } else {
                items(filteredLessons, key = { it.id }) { lesson ->
                    val isDone = lesson.id in completedIds
                    val accent = if (lesson.chapterNumber == 1) ElectricBlue else SubtleCyan
                    LabCard(
                        highlighted = isDone,
                        accentColor = if (isDone) EmeraldSuccess else accent,
                        onClick = { onOpenLesson(lesson.id) },
                        modifier = Modifier.testTag("lesson_card_${lesson.id}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background((if (isDone) EmeraldSuccess else accent).copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isDone) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = "تکمیل شده", tint = EmeraldSuccess)
                                } else {
                                    Text(
                                        PersianUtils.formatNumber(lesson.orderInChapter),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = accent,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    PersianUtils.biLabel(lesson.titleFa, lesson.titleEn),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TextPrimary
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    TechPill("فصل ${PersianUtils.formatNumber(lesson.chapterNumber)}", accent)
                                    TechPill(lesson.difficulty.titleFa, NeonPurple)
                                    TechPill("${PersianUtils.formatNumber(lesson.estimatedMinutes)} دقیقه", TextSecondary)
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun ChapterChip(
    text: String,
    selected: Boolean,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(48.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = if (selected) accent.copy(alpha = 0.22f) else CharcoalCard,
        border = BorderStroke(1.dp, if (selected) accent else SurfaceStroke)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 6.dp)) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) accent else TextSecondary,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                maxLines = 1
            )
        }
    }
}

@Composable
fun LessonDetailScreen(
    lesson: Lesson,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onMarkComplete: (Boolean) -> Unit
) {
    var selectedExerciseOption by remember(lesson.id) { mutableIntStateOf(-1) }
    var exerciseChecked by remember(lesson.id) { mutableStateOf(false) }
    var expandedReviewIndex by remember(lesson.id) { mutableIntStateOf(-1) }
    val exerciseCorrect = exerciseChecked && selectedExerciseOption == lesson.exercise.correctIndex
    val accent = if (lesson.chapterNumber == 1) ElectricBlue else SubtleCyan

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepBlack)
    ) {
        ScreenHeader(
            title = lesson.titleFa,
            subtitle = "فصل ${PersianUtils.formatNumber(lesson.chapterNumber)} • ${PersianUtils.ltr(lesson.titleEn)}",
            onBack = onBack,
            trailing = {
                if (isCompleted) {
                    TechPill("تکمیل شده", EmeraldSuccess)
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Illustration
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(22.dp))
                ) {
                    Image(
                        painter = painterResource(lesson.imageRes),
                        contentDescription = lesson.titleFa,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        TechPill(lesson.difficulty.titleFa, NeonPurple)
                        TechPill("${PersianUtils.formatNumber(lesson.estimatedMinutes)} دقیقه مطالعه", SubtleCyan)
                        TechPill("+${PersianUtils.formatNumber(lesson.xpReward)} XP", EmeraldSuccess)
                    }
                }
            }

            // Definition & Purpose
            item {
                LabCard(highlighted = true, accentColor = accent) {
                    SectionHeading("تعریف و هدف آموزشی", accent = accent)
                    Spacer(Modifier.height(10.dp))
                    Text(lesson.definition, style = MaterialTheme.typography.bodyLarge, color = TextPrimary, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.height(10.dp))
                    Text(lesson.purposeAndBody, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
            }

            // Comparison Table (if available)
            lesson.comparisonTable?.let { table ->
                item {
                    LabCard(accentColor = ElectricBlue) {
                        SectionHeading(table.title, accent = ElectricBlue)
                        Spacer(Modifier.height(12.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = CharcoalElevated,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(ElectricBlue.copy(alpha = 0.2f))
                                        .padding(10.dp)
                                ) {
                                    table.headers.forEachIndexed { idx, h ->
                                        Text(
                                            text = h,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TextPrimary,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.weight(if (idx == 0) 1.2f else 1f)
                                        )
                                    }
                                }
                                table.rows.forEachIndexed { rIdx, row ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(if (rIdx % 2 == 0) Color.Transparent else DeepBlack.copy(alpha = 0.28f))
                                            .padding(10.dp)
                                    ) {
                                        Text(
                                            row.feature,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SubtleCyan,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.weight(1.2f)
                                        )
                                        row.values.forEach { v ->
                                            Text(
                                                v,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = TextSecondary,
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Applications & Specs & Real Examples
            item {
                LabCard(accentColor = NeonPurple) {
                    SectionHeading("کاربردهای عملی", accent = NeonPurple)
                    Spacer(Modifier.height(8.dp))
                    lesson.applications.forEach { BulletLine(it, NeonPurple) }
                    Spacer(Modifier.height(12.dp))
                    SectionHeading("ویژگی‌های فنی مهم", accent = SubtleCyan)
                    Spacer(Modifier.height(8.dp))
                    lesson.technicalSpecs.forEach { BulletLine(it, SubtleCyan) }
                    Spacer(Modifier.height(12.dp))
                    SectionHeading("مثال‌های سخت‌افزاری واقعی", accent = ElectricBlue)
                    Spacer(Modifier.height(8.dp))
                    lesson.realExamples.forEach { BulletLine(it, ElectricBlue) }
                }
            }

            // Common Mistakes
            item {
                LabCard(accentColor = RoseError) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.ErrorOutline, contentDescription = null, tint = RoseError)
                        Text("اشتباهات رایج و باورهای غلط", style = MaterialTheme.typography.titleMedium, color = RoseError, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(8.dp))
                    lesson.commonMistakes.forEach { BulletLine(it, RoseError) }
                }
            }

            // Interactive Identification Exercise
            item {
                LabCard(highlighted = true, accentColor = AmberWarning) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Lightbulb, contentDescription = null, tint = AmberWarning)
                        Text("تمرین تعاملی درس", style = MaterialTheme.typography.titleMedium, color = AmberWarning, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(lesson.exercise.prompt, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                    Spacer(Modifier.height(10.dp))
                    lesson.exercise.options.forEachIndexed { idx, opt ->
                        val isSelected = selectedExerciseOption == idx
                        val borderCol = when {
                            exerciseChecked && idx == lesson.exercise.correctIndex -> EmeraldSuccess
                            exerciseChecked && isSelected && idx != lesson.exercise.correctIndex -> RoseError
                            isSelected -> AmberWarning
                            else -> SurfaceStroke
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable(enabled = !exerciseChecked) { selectedExerciseOption = idx },
                            shape = RoundedCornerShape(12.dp),
                            color = borderCol.copy(alpha = if (isSelected || (exerciseChecked && idx == lesson.exercise.correctIndex)) 0.16f else 0.04f),
                            border = BorderStroke(1.2.dp, borderCol)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = if (isSelected) Icons.Default.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                    contentDescription = null,
                                    tint = borderCol,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(opt, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                            }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    NeonButton(
                        text = if (exerciseChecked) "بررسی مجدد تمرین" else "بررسی پاسخ",
                        accent = AmberWarning,
                        enabled = selectedExerciseOption != -1,
                        onClick = {
                            if (exerciseChecked) {
                                exerciseChecked = false
                                selectedExerciseOption = -1
                            } else {
                                exerciseChecked = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    AnimatedVisibility(visible = exerciseChecked) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = (if (exerciseCorrect) EmeraldSuccess else RoseError).copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = (if (exerciseCorrect) "آفرین! پاسخ صحیح است.\n" else "پاسخ صحیح گزینه دیگری است:\n") + lesson.exercise.explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }

            // Summary
            item {
                LabCard(accentColor = EmeraldSuccess) {
                    SectionHeading("خلاصه درس", accent = EmeraldSuccess)
                    Spacer(Modifier.height(8.dp))
                    Text(lesson.summary, style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
                }
            }

            // Review Questions
            item {
                LabCard(accentColor = ElectricBlue) {
                    SectionHeading("سوالات مروری", accent = ElectricBlue)
                    Spacer(Modifier.height(8.dp))
                    lesson.reviewQuestions.forEachIndexed { idx, rq ->
                        val open = expandedReviewIndex == idx
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(CharcoalElevated)
                                .clickable { expandedReviewIndex = if (open) -1 else idx }
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(rq.question, style = MaterialTheme.typography.bodyMedium, color = TextPrimary, modifier = Modifier.weight(1f))
                                Icon(
                                    if (open) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = "نمایش پاسخ",
                                    tint = ElectricBlue
                                )
                            }
                            AnimatedVisibility(visible = open) {
                                Text(
                                    text = "پاسخ: ${rq.answer}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SubtleCyan,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Complete Lesson Button
            item {
                NeonButton(
                    text = if (isCompleted) "درس قبلاً تکمیل شده (ثبت مجدد تمرین)" else "تکمیل درس و دریافت +${PersianUtils.formatNumber(lesson.xpReward)} XP",
                    icon = Icons.Default.CheckCircle,
                    accent = if (isCompleted) EmeraldSuccess else NeonPurple,
                    testTag = "complete_lesson_button",
                    onClick = { onMarkComplete(exerciseCorrect) },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun BulletLine(text: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .padding(top = 9.dp)
                .size(6.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(text, style = MaterialTheme.typography.bodyMedium, color = TextSecondary, modifier = Modifier.weight(1f))
    }
}
