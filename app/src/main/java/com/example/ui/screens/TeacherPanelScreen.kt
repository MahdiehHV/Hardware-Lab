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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.local.CustomQuestionEntity
import com.example.data.local.DescriptiveAnswerEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.LabCard
import com.example.ui.components.NeonButton
import com.example.ui.components.ScreenHeader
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
fun TeacherPanelScreen(
    isUnlocked: Boolean,
    allProfiles: List<StudentProfileEntity>,
    allQuizAttempts: List<QuizAttemptEntity>,
    allDescriptiveAnswers: List<DescriptiveAnswerEntity>,
    allAssignments: List<TeacherAssignmentEntity>,
    customQuestions: List<CustomQuestionEntity>,
    onBack: () -> Unit,
    onUnlock: (String) -> Boolean,
    onLock: () -> Unit,
    onCreateStudent: (String, String) -> Unit,
    onExportStudentReport: (Int) -> Unit,
    onGradeDescriptive: (Int, Int, String) -> Unit,
    onAddAssignment: (Int, String, String, String) -> Unit,
    onDeleteAssignment: (Int) -> Unit,
    onAddCustomQuestion: (String, String, String, String, String, String, String, Int, String) -> Unit,
    onDeleteCustomQuestion: (Int) -> Unit
) {
    if (!isUnlocked) {
        var pin by remember { mutableStateOf("") }
        var error by remember { mutableStateOf(false) }

        Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
            ScreenHeader(
                title = "پنل هنرآموز",
                subtitle = "ورود محافظت‌شده با رمز محلی (آفلاین)",
                onBack = onBack
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LabCard(highlighted = true, accentColor = RoseError, modifier = Modifier.fillMaxWidth()) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = RoseError, modifier = Modifier.size(48.dp))
                        Text("ورود به پنل مدیریت هنرآموز", style = MaterialTheme.typography.titleLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
                        Text(
                            "تمام اطلاعات دانش‌آموزان فقط روی همین دستگاه ذخیره می‌شود. رمز پیش‌فرض: 1234",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                        OutlinedTextField(
                            value = pin,
                            onValueChange = { pin = it.filter { ch -> ch.isDigit() }.take(8); error = false },
                            label = { Text("رمز PIN هنرآموز") },
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            isError = error,
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("teacher_pin_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = RoseError,
                                unfocusedBorderColor = SurfaceStroke,
                                focusedContainerColor = CharcoalElevated,
                                unfocusedContainerColor = CharcoalElevated
                            )
                        )
                        if (error) {
                            Text("رمز وارد شده اشتباه است!", style = MaterialTheme.typography.bodySmall, color = RoseError)
                        }
                        NeonButton(
                            text = "باز کردن قفل پنل",
                            icon = Icons.Default.Lock,
                            accent = RoseError,
                            testTag = "teacher_unlock_btn",
                            onClick = {
                                if (!onUnlock(pin)) error = true
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
        return
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("هنرجویان", "تشریحی", "تکالیف", "بانک سوال")

    Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
        ScreenHeader(
            title = "پنل هنرآموز (فعال)",
            subtitle = "مدیریت محلی بدون نیاز به اینترنت",
            onBack = onBack,
            trailing = {
                IconButton(onClick = onLock) {
                    Icon(Icons.Default.Lock, contentDescription = "قفل پنل", tint = RoseError)
                }
            }
        )

        TabRow(selectedTabIndex = selectedTab, containerColor = CharcoalCard, contentColor = RoseError) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = {
                        Text(label, style = MaterialTheme.typography.labelMedium, color = if (selectedTab == idx) RoseError else TextSecondary)
                    }
                )
            }
        }

        when (selectedTab) {
            0 -> TeacherStudentsTab(allProfiles, allQuizAttempts, onCreateStudent, onExportStudentReport)
            1 -> TeacherDescriptiveTab(allProfiles, allDescriptiveAnswers, onGradeDescriptive)
            2 -> TeacherAssignmentsTab(allProfiles, allAssignments, onAddAssignment, onDeleteAssignment)
            else -> TeacherQuestionsTab(customQuestions, onAddCustomQuestion, onDeleteCustomQuestion)
        }
    }
}

@Composable
private fun TeacherStudentsTab(
    profiles: List<StudentProfileEntity>,
    attempts: List<QuizAttemptEntity>,
    onCreate: (String, String) -> Unit,
    onExportReport: (Int) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var group by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            LabCard(accentColor = ElectricBlue) {
                Text("ایجاد پروفایل محلی دانش‌آموز", style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("نام و نام خانوادگی") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = group,
                    onValueChange = { group = it },
                    label = { Text("کلاس / گروه آموزشی") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))
                NeonButton(
                    text = "افزودن دانش‌آموز به دستگاه",
                    icon = Icons.Default.Add,
                    accent = ElectricBlue,
                    onClick = {
                        if (name.isNotBlank()) {
                            onCreate(name, group)
                            name = ""
                            group = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        items(profiles, key = { it.id }) { p ->
            val pAttempts = attempts.filter { it.profileId == p.id }
            val avg = if (pAttempts.isEmpty()) 0 else pAttempts.map { if (it.total == 0) 0 else (it.score * 100) / it.total }.average().toInt()
            LabCard(highlighted = true, accentColor = NeonPurple) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(p.name, style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                        Text(p.gradeOrGroup, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    TechPill("${PersianUtils.formatNumber(p.xp)} XP", SubtleCyan)
                }
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    TechPill("آزمون‌ها: ${PersianUtils.formatNumber(pAttempts.size)}", ElectricBlue)
                    TechPill("میانگین: ${PersianUtils.formatPercent(avg)}", EmeraldSuccess)
                    TechPill("مونتاژ: ${PersianUtils.formatNumber(p.completedAssemblies)}", AmberWarning)
                }
                Spacer(Modifier.height(8.dp))
                NeonButton(
                    text = "دریافت کارنامه PDF این دانش‌آموز",
                    icon = Icons.Default.PictureAsPdf,
                    accent = SubtleCyan,
                    onClick = { onExportReport(p.id) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun TeacherDescriptiveTab(
    profiles: List<StudentProfileEntity>,
    answers: List<DescriptiveAnswerEntity>,
    onGrade: (Int, Int, String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (answers.isEmpty()) {
            item {
                EmptyStatePanel(
                    icon = Icons.Default.AdminPanelSettings,
                    title = "پاسخ تشریحی وجود ندارد",
                    message = "وقتی هنرجو به سوالات تشریحی آزمون پاسخ دهد، اینجا برای نمره‌دهی نمایش داده می‌شود."
                )
            }
        } else {
            items(answers, key = { it.id }) { da ->
                val student = profiles.find { it.id == da.profileId }?.name ?: "هنرجو"
                var scoreText by remember(da.id) { mutableStateOf(da.teacherScore?.toString() ?: "") }
                var noteText by remember(da.id) { mutableStateOf(da.teacherNote) }
                LabCard(accentColor = if (da.teacherScore != null) EmeraldSuccess else AmberWarning) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(student, style = MaterialTheme.typography.titleSmall, color = SubtleCyan)
                        TechPill(
                            if (da.teacherScore != null) "نمره: ${PersianUtils.formatNumber(da.teacherScore)}/۲۰" else "در انتظار نمره",
                            if (da.teacherScore != null) EmeraldSuccess else AmberWarning
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(da.questionText, style = MaterialTheme.typography.bodySmall, color = TextPrimary, fontWeight = FontWeight.Bold)
                    Text("پاسخ هنرجو: ${da.studentAnswer}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    Text("پاسخ نمونه: ${da.modelAnswer}", style = MaterialTheme.typography.bodySmall, color = EmeraldSuccess)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = scoreText,
                            onValueChange = { scoreText = it.filter { ch -> ch.isDigit() }.take(2) },
                            label = { Text("نمره (۰-۲۰)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(0.9f)
                        )
                        OutlinedTextField(
                            value = noteText,
                            onValueChange = { noteText = it },
                            label = { Text("نظر هنرآموز") },
                            singleLine = true,
                            modifier = Modifier.weight(1.8f)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    NeonButton(
                        text = "ثبت نمره و بازخورد",
                        accent = EmeraldSuccess,
                        onClick = {
                            val s = scoreText.toIntOrNull() ?: 0
                            onGrade(da.id, s, noteText)
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun TeacherAssignmentsTab(
    profiles: List<StudentProfileEntity>,
    assignments: List<TeacherAssignmentEntity>,
    onAdd: (Int, String, String, String) -> Unit,
    onDelete: (Int) -> Unit
) {
    var selectedProfileId by remember(profiles) { mutableIntStateOf(profiles.firstOrNull()?.id ?: 1) }
    var title by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var targetRoute by remember { mutableStateOf("lessons") }

    val targets = listOf("lessons" to "درس‌ها", "lab3d" to "آزمایشگاه ۳D", "assembly" to "مونتاژ", "quizzes" to "آزمون‌ها")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            LabCard(accentColor = AmberWarning) {
                Text("تعیین تکلیف محلی برای دانش‌آموز", style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    profiles.take(4).forEach { p ->
                        val active = p.id == selectedProfileId
                        Surface(
                            modifier = Modifier.height(48.dp).clickable { selectedProfileId = p.id },
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) NeonPurple.copy(alpha = 0.25f) else CharcoalElevated,
                            border = BorderStroke(1.dp, if (active) NeonPurple else SurfaceStroke)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 10.dp)) {
                                Text(p.name, style = MaterialTheme.typography.labelSmall, color = TextPrimary, maxLines = 1)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("عنوان تکلیف") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("توضیح / موعد") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    targets.forEach { (r, label) ->
                        val active = targetRoute == r
                        Surface(
                            modifier = Modifier.weight(1f).height(48.dp).clickable { targetRoute = r },
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) ElectricBlue.copy(alpha = 0.25f) else CharcoalElevated,
                            border = BorderStroke(1.dp, if (active) ElectricBlue else SurfaceStroke)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(label, style = MaterialTheme.typography.labelSmall, color = TextPrimary)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                NeonButton(
                    text = "ثبت تکلیف روی دستگاه",
                    accent = AmberWarning,
                    onClick = {
                        if (title.isNotBlank()) {
                            onAdd(selectedProfileId, title, targetRoute, note)
                            title = ""
                            note = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        items(assignments, key = { it.id }) { a ->
            val st = profiles.find { it.id == a.profileId }?.name ?: "هنرجو"
            LabCard(contentPadding = PaddingValues(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(a.title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text("$st • ${if (a.completed) "انجام‌شده ✓" else "در انتظار"}", style = MaterialTheme.typography.labelSmall, color = if (a.completed) EmeraldSuccess else AmberWarning)
                    }
                    IconButton(onClick = { onDelete(a.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "حذف تکلیف", tint = RoseError)
                    }
                }
            }
        }
    }
}

@Composable
private fun TeacherQuestionsTab(
    customQuestions: List<CustomQuestionEntity>,
    onAdd: (String, String, String, String, String, String, String, Int, String) -> Unit,
    onDelete: (Int) -> Unit
) {
    var category by remember { mutableStateOf("مادربرد") }
    var difficulty by remember { mutableStateOf("مقدماتی") }
    var q by remember { mutableStateOf("") }
    var a by remember { mutableStateOf("") }
    var b by remember { mutableStateOf("") }
    var c by remember { mutableStateOf("") }
    var d by remember { mutableStateOf("") }
    var correctIdx by remember { mutableIntStateOf(0) }
    var exp by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            LabCard(accentColor = EmeraldSuccess) {
                Text("افزودن سوال چهارگزینه‌ای آفلاین", style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("مادربرد", "پردازنده").forEach { cat ->
                        Surface(
                            modifier = Modifier.weight(1f).height(48.dp).clickable { category = cat },
                            shape = RoundedCornerShape(10.dp),
                            color = if (category == cat) ElectricBlue.copy(alpha = 0.25f) else CharcoalElevated,
                            border = BorderStroke(1.dp, if (category == cat) ElectricBlue else SurfaceStroke)
                        ) { Box(contentAlignment = Alignment.Center) { Text(cat, color = TextPrimary, style = MaterialTheme.typography.labelSmall) } }
                    }
                    listOf("مقدماتی", "متوسط", "پیشرفته").forEach { df ->
                        Surface(
                            modifier = Modifier.weight(1f).height(48.dp).clickable { difficulty = df },
                            shape = RoundedCornerShape(10.dp),
                            color = if (difficulty == df) NeonPurple.copy(alpha = 0.25f) else CharcoalElevated,
                            border = BorderStroke(1.dp, if (difficulty == df) NeonPurple else SurfaceStroke)
                        ) { Box(contentAlignment = Alignment.Center) { Text(df, color = TextPrimary, style = MaterialTheme.typography.labelSmall) } }
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = q, onValueChange = { q = it }, label = { Text("متن سوال") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(value = a, onValueChange = { a = it }, label = { Text("گزینه ۱") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = b, onValueChange = { b = it }, label = { Text("گزینه ۲") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = c, onValueChange = { c = it }, label = { Text("گزینه ۳") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = d, onValueChange = { d = it }, label = { Text("گزینه ۴") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(6.dp))
                Text("گزینه صحیح:", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    (0..3).forEach { i ->
                        Surface(
                            modifier = Modifier.weight(1f).height(48.dp).clickable { correctIdx = i },
                            shape = RoundedCornerShape(10.dp),
                            color = if (correctIdx == i) EmeraldSuccess.copy(alpha = 0.25f) else CharcoalElevated,
                            border = BorderStroke(1.dp, if (correctIdx == i) EmeraldSuccess else SurfaceStroke)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("گزینه ${PersianUtils.formatNumber(i + 1)}", style = MaterialTheme.typography.labelSmall, color = TextPrimary)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(value = exp, onValueChange = { exp = it }, label = { Text("توضیح تشریحی پاسخ") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(10.dp))
                NeonButton(
                    text = "ذخیره سوال در بانک آفلاین",
                    accent = EmeraldSuccess,
                    onClick = {
                        onAdd(category, difficulty, q, a, b, c, d, correctIdx, exp)
                        q = ""; a = ""; b = ""; c = ""; d = ""; exp = ""
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        items(customQuestions, key = { it.id }) { cq ->
            LabCard(contentPadding = PaddingValues(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(cq.question, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                        Text("${cq.category} • ${cq.difficulty}", style = MaterialTheme.typography.labelSmall, color = SubtleCyan)
                    }
                    IconButton(onClick = { onDelete(cq.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "حذف سوال", tint = RoseError)
                    }
                }
            }
        }
    }
}
