package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.QuestionBank
import com.example.data.local.DescriptiveAnswerEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.model.DifficultyLevel
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion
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
import kotlinx.coroutines.delay

@Composable
fun QuizzesScreen(
    customQuestions: List<QuizQuestion>,
    quizAttempts: List<QuizAttemptEntity>,
    descriptiveAnswers: List<DescriptiveAnswerEntity>,
    onBack: () -> Unit,
    onQuizFinished: (title: String, category: String, difficulty: String, type: String, score: Int, total: Int, durationSec: Int) -> Unit,
    onSaveDescriptive: (QuizQuestion, String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("جامع") }
    var selectedDifficulty by remember { mutableStateOf<DifficultyLevel?>(null) }
    var selectedType by remember { mutableStateOf(QuestionType.MCQ) }
    var timedMode by remember { mutableStateOf(false) }

    var activeSession by remember { mutableStateOf<List<QuizQuestion>?>(null) }
    var activeIdx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var chosenOption by remember { mutableIntStateOf(-1) }
    var descriptiveText by remember { mutableStateOf("") }
    var descriptiveSaved by remember { mutableStateOf(false) }
    var elapsedSec by remember { mutableIntStateOf(0) }
    var remainingSec by remember { mutableIntStateOf(180) }
    var sessionDone by remember { mutableStateOf(false) }

    val availableCount = remember(selectedCategory, selectedDifficulty, selectedType, customQuestions) {
        QuestionBank.getQuestions(selectedCategory, selectedDifficulty, selectedType, customQuestions).size
    }

    // Live timer during quiz session
    LaunchedEffect(activeSession, sessionDone) {
        if (activeSession != null && !sessionDone) {
            while (!sessionDone) {
                delay(1000L)
                elapsedSec++
                if (timedMode) {
                    if (remainingSec > 0) remainingSec--
                    else {
                        sessionDone = true
                        if (selectedType != QuestionType.DESCRIPTIVE) {
                            val list = activeSession ?: emptyList()
                            onQuizFinished(
                                "آزمون ${selectedType.titleFa} ($selectedCategory)",
                                selectedCategory,
                                selectedDifficulty?.titleFa ?: "ترکیبی",
                                selectedType.titleFa,
                                score,
                                list.size,
                                elapsedSec
                            )
                        }
                    }
                }
            }
        }
    }

    BackHandler(enabled = activeSession != null) {
        activeSession = null
    }

    val session = activeSession
    if (session != null) {
        val currentQ = session.getOrNull(activeIdx)
        Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
            ScreenHeader(
                title = "آزمون ${selectedType.titleFa}",
                subtitle = if (sessionDone) "نتیجه نهایی" else "سوال ${PersianUtils.formatNumber(activeIdx + 1)} از ${PersianUtils.formatNumber(session.size)}",
                onBack = { activeSession = null },
                trailing = {
                    if (timedMode && !sessionDone) {
                        val m = remainingSec / 60
                        val s = remainingSec % 60
                        TechPill(
                            "${PersianUtils.formatNumber(m)}:${PersianUtils.toPersianDigits(s.toString().padStart(2, '0'))}",
                            if (remainingSec < 30) RoseError else AmberWarning
                        )
                    }
                }
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (sessionDone || currentQ == null) {
                    val pct = if (session.isEmpty()) 0 else (score * 100) / session.size
                    item {
                        LabCard(highlighted = true, accentColor = if (pct >= 70) EmeraldSuccess else AmberWarning) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(52.dp))
                                Text("آزمون با موفقیت ثبت شد", style = MaterialTheme.typography.headlineSmall, color = TextPrimary, fontWeight = FontWeight.Bold)
                                if (selectedType == QuestionType.DESCRIPTIVE) {
                                    Text(
                                        "پاسخ‌های تشریحی شما در پایگاه‌داده آفلاین ذخیره شدند و در پنل هنرآموز قابل بازبینی و نمره‌دهی هستند.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextSecondary
                                    )
                                } else {
                                    Text(
                                        "امتیاز: ${PersianUtils.formatNumber(score)} از ${PersianUtils.formatNumber(session.size)} (${PersianUtils.formatPercent(pct)})",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = SubtleCyan,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        "زمان سپری‌شده: ${PersianUtils.formatNumber(elapsedSec)} ثانیه",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary
                                    )
                                }
                                Spacer(Modifier.height(6.dp))
                                NeonButton("بازگشت به مرکز آزمون‌ها", accent = NeonPurple, onClick = { activeSession = null }, modifier = Modifier.fillMaxWidth())
                            }
                        }
                    }
                } else {
                    item {
                        LinearProgressIndicator(
                            progress = { (activeIdx + 1).toFloat() / session.size },
                            modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(4.dp)),
                            color = EmeraldSuccess,
                            trackColor = CharcoalElevated
                        )
                    }
                    item {
                        LabCard(highlighted = true, accentColor = NeonPurple) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                TechPill(currentQ.category, ElectricBlue)
                                TechPill(currentQ.difficulty.titleFa, NeonPurple)
                                if (currentQ.isCustom) TechPill("سوال هنرآموز", AmberWarning)
                            }
                            Spacer(Modifier.height(10.dp))
                            Text(currentQ.question, style = MaterialTheme.typography.titleLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
                        }
                    }

                    if (currentQ.type == QuestionType.DESCRIPTIVE) {
                        item {
                            LabCard(accentColor = ElectricBlue) {
                                Text(
                                    "ارزیابی آفلاین: این برنامه به هوش مصنوعی ابری متصل نمی‌شود؛ پاسخ شما ذخیره شده و با پاسخ نمونه و معیار نمره‌دهی مقایسه می‌شود.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = AmberWarning
                                )
                                Spacer(Modifier.height(10.dp))
                                OutlinedTextField(
                                    value = descriptiveText,
                                    onValueChange = { descriptiveText = it },
                                    modifier = Modifier.fillMaxWidth().height(140.dp),
                                    placeholder = { Text("پاسخ تشریحی خود را اینجا بنویسید...") },
                                    shape = RoundedCornerShape(14.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = NeonPurple,
                                        unfocusedBorderColor = SurfaceStroke,
                                        focusedContainerColor = CharcoalElevated,
                                        unfocusedContainerColor = CharcoalElevated
                                    )
                                )
                                Spacer(Modifier.height(10.dp))
                                NeonButton(
                                    text = if (descriptiveSaved) "ذخیره شد • رفتن به سوال بعد" else "ذخیره پاسخ و مشاهده پاسخ نمونه",
                                    accent = if (descriptiveSaved) EmeraldSuccess else NeonPurple,
                                    enabled = descriptiveText.trim().length >= 5 || descriptiveSaved,
                                    onClick = {
                                        if (!descriptiveSaved) {
                                            onSaveDescriptive(currentQ, descriptiveText)
                                            descriptiveSaved = true
                                        } else {
                                            if (activeIdx < session.lastIndex) {
                                                activeIdx++
                                                descriptiveText = ""
                                                descriptiveSaved = false
                                            } else {
                                                sessionDone = true
                                            }
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                        item {
                            AnimatedVisibility(visible = descriptiveSaved) {
                                LabCard(highlighted = true, accentColor = EmeraldSuccess) {
                                    Text("پاسخ نمونه کتاب درسی:", style = MaterialTheme.typography.titleSmall, color = EmeraldSuccess, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.height(4.dp))
                                    Text(currentQ.modelAnswer, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                                    if (currentQ.rubricCriteria.isNotEmpty()) {
                                        Spacer(Modifier.height(10.dp))
                                        Text("معیارهای ارزیابی:", style = MaterialTheme.typography.titleSmall, color = SubtleCyan)
                                        currentQ.rubricCriteria.forEach { c ->
                                            Text("• $c", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        val opts = if (currentQ.type == QuestionType.TRUE_FALSE) {
                            listOf("صحیح", "غلط")
                        } else {
                            currentQ.options
                        }
                        val answered = chosenOption != -1
                        items(opts.withIndex().toList()) { (optIdx, label) ->
                            val borderCol = when {
                                answered && optIdx == currentQ.correctIndex -> EmeraldSuccess
                                answered && optIdx == chosenOption -> RoseError
                                else -> SurfaceStroke
                            }
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !answered) {
                                        chosenOption = optIdx
                                        if (optIdx == currentQ.correctIndex) score++
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = borderCol.copy(alpha = if (answered && (optIdx == currentQ.correctIndex || optIdx == chosenOption)) 0.2f else 0.06f),
                                border = BorderStroke(1.2.dp, borderCol)
                            ) {
                                Text(label, style = MaterialTheme.typography.bodyLarge, color = TextPrimary, modifier = Modifier.padding(14.dp))
                            }
                        }
                        if (answered) {
                            item {
                                val ok = chosenOption == currentQ.correctIndex
                                LabCard(highlighted = true, accentColor = if (ok) EmeraldSuccess else RoseError) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(
                                            if (ok) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
                                            contentDescription = null,
                                            tint = if (ok) EmeraldSuccess else RoseError
                                        )
                                        Text(
                                            if (ok) "پاسخ صحیح!" else "پاسخ نادرست",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = if (ok) EmeraldSuccess else RoseError,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(Modifier.height(6.dp))
                                    Text(currentQ.explanation, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                                    Spacer(Modifier.height(10.dp))
                                    NeonButton(
                                        text = if (activeIdx == session.lastIndex) "پایان و ثبت نتیجه" else "سوال بعدی",
                                        accent = ElectricBlue,
                                        onClick = {
                                            if (activeIdx < session.lastIndex) {
                                                activeIdx++
                                                chosenOption = -1
                                            } else {
                                                sessionDone = true
                                                onQuizFinished(
                                                    "آزمون ${selectedType.titleFa} ($selectedCategory)",
                                                    selectedCategory,
                                                    selectedDifficulty?.titleFa ?: "ترکیبی",
                                                    selectedType.titleFa,
                                                    score,
                                                    session.size,
                                                    elapsedSec
                                                )
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    } else {
        Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
            ScreenHeader(
                title = "آزمون‌ها و ارزیابی",
                subtitle = "چهارگزینه‌ای، صحیح/غلط و تشریحی (کاملاً آفلاین)",
                onBack = onBack
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    LabCard(highlighted = true, accentColor = EmeraldSuccess) {
                        SectionHeading("تنظیم آزمون جدید", accent = EmeraldSuccess)
                        Spacer(Modifier.height(10.dp))

                        Text("نوع سوال:", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            QuestionType.entries.forEach { t ->
                                QuizFilterChip(t.titleFa, selectedType == t, NeonPurple, Modifier.weight(1f)) { selectedType = t }
                            }
                        }

                        Spacer(Modifier.height(10.dp))
                        Text("موضوع آزمون:", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("جامع", "مادربرد", "پردازنده").forEach { cat ->
                                QuizFilterChip(cat, selectedCategory == cat, ElectricBlue, Modifier.weight(1f)) { selectedCategory = cat }
                            }
                        }

                        Spacer(Modifier.height(10.dp))
                        Text("سطح دشواری:", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            QuizFilterChip("همه", selectedDifficulty == null, SubtleCyan, Modifier.weight(1f)) { selectedDifficulty = null }
                            DifficultyLevel.entries.forEach { d ->
                                QuizFilterChip(d.titleFa, selectedDifficulty == d, SubtleCyan, Modifier.weight(1f)) { selectedDifficulty = d }
                            }
                        }

                        if (selectedType != QuestionType.DESCRIPTIVE) {
                            Spacer(Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Default.Timer, contentDescription = null, tint = AmberWarning, modifier = Modifier.size(20.dp))
                                    Text("حالت زمان‌دار (۳ دقیقه)", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                                }
                                Switch(
                                    checked = timedMode,
                                    onCheckedChange = { timedMode = it },
                                    colors = SwitchDefaults.colors(checkedThumbColor = DeepBlack, checkedTrackColor = AmberWarning)
                                )
                            }
                        }

                        Spacer(Modifier.height(12.dp))
                        NeonButton(
                            text = if (availableCount > 0) "شروع آزمون (${PersianUtils.formatNumber(availableCount.coerceAtMost(10))} سوال)" else "سوالی با این فیلتر موجود نیست",
                            icon = Icons.Default.Quiz,
                            accent = EmeraldSuccess,
                            enabled = availableCount > 0,
                            testTag = "start_quiz_button",
                            onClick = {
                                val pool = QuestionBank.getQuestions(selectedCategory, selectedDifficulty, selectedType, customQuestions)
                                    .shuffled()
                                    .take(10)
                                activeSession = pool
                                activeIdx = 0
                                score = 0
                                chosenOption = -1
                                descriptiveText = ""
                                descriptiveSaved = false
                                elapsedSec = 0
                                remainingSec = 180
                                sessionDone = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                // History
                item {
                    SectionHeading(
                        title = "سوابق آزمون‌ها",
                        subtitle = "${PersianUtils.formatNumber(quizAttempts.size)} آزمون و ${PersianUtils.formatNumber(descriptiveAnswers.size)} پاسخ تشریحی",
                        accent = ElectricBlue
                    )
                }

                if (quizAttempts.isEmpty() && descriptiveAnswers.isEmpty()) {
                    item {
                        EmptyStatePanel(
                            icon = Icons.Default.History,
                            title = "هنوز آزمونی ثبت نشده",
                            message = "اولین آزمون خود را از بخش بالا شروع کنید تا نتایج به‌صورت آفلاین ذخیره شوند."
                        )
                    }
                } else {
                    items(quizAttempts.take(8), key = { "qa_${it.id}" }) { att ->
                        val pct = if (att.total == 0) 0 else (att.score * 100) / att.total
                        LabCard(accentColor = if (pct >= 70) EmeraldSuccess else AmberWarning, contentPadding = PaddingValues(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(att.quizTitle, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                                    Text("${att.difficulty} • ${PersianUtils.formatJalaliDate(att.timestamp)}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                }
                                TechPill(
                                    "${PersianUtils.formatNumber(att.score)}/${PersianUtils.formatNumber(att.total)} (${PersianUtils.formatPercent(pct)})",
                                    if (pct >= 70) EmeraldSuccess else AmberWarning
                                )
                            }
                        }
                    }

                    items(descriptiveAnswers.take(5), key = { "da_${it.id}" }) { da ->
                        LabCard(accentColor = NeonPurple, contentPadding = PaddingValues(12.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("پاسخ تشریحی ذخیره‌شده", style = MaterialTheme.typography.labelMedium, color = NeonPurple)
                                TechPill(
                                    if (da.teacherScore != null) "نمره: ${PersianUtils.formatNumber(da.teacherScore)}/۲۰" else "در انتظار بازبینی",
                                    if (da.teacherScore != null) EmeraldSuccess else AmberWarning
                                )
                            }
                            Spacer(Modifier.height(4.dp))
                            Text(da.questionText, style = MaterialTheme.typography.bodySmall, color = TextPrimary, fontWeight = FontWeight.Bold)
                            Text("پاسخ شما: ${da.studentAnswer}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            if (da.teacherNote.isNotBlank()) {
                                Text("نظر هنرآموز: ${da.teacherNote}", style = MaterialTheme.typography.bodySmall, color = SubtleCyan)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizFilterChip(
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
        shape = RoundedCornerShape(10.dp),
        color = if (selected) accent.copy(alpha = 0.22f) else CharcoalCard,
        border = BorderStroke(1.dp, if (selected) accent else SurfaceStroke)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 4.dp)) {
            Text(
                text,
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) accent else TextSecondary,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                maxLines = 1
            )
        }
    }
}
