package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.GlossaryAndFaqContent
import com.example.data.content.LabsAndGamesContent
import com.example.data.model.MediaGuide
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
import com.example.ui.theme.SubtleCyan
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.utils.PersianUtils

@Composable
fun ReferenceHubScreen(
    initialTab: Int, // 0=Glossary, 1=Offline QA, 2=Media Guides
    onBack: () -> Unit,
    onOpenLesson: (String) -> Unit
) {
    var selectedTab by remember(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 2)) }
    val tabs = listOf("واژه‌نامه", "پرسش و پاسخ", "راهنمای تصویری")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepBlack)
    ) {
        ScreenHeader(
            title = tabs[selectedTab],
            subtitle = "منابع مرجع کاملاً آفلاین • بدون اتصال به اینترنت",
            onBack = onBack
        )

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = CharcoalCard,
            contentColor = NeonPurple
        ) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = {
                        Text(
                            label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selectedTab == idx) NeonPurple else TextSecondary
                        )
                    }
                )
            }
        }

        when (selectedTab) {
            0 -> GlossaryTabContent(onOpenLesson = onOpenLesson)
            1 -> OfflineQaTabContent(onOpenLesson = onOpenLesson)
            else -> MediaGuidesTabContent()
        }
    }
}

@Composable
private fun GlossaryTabContent(onOpenLesson: (String) -> Unit) {
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("همه") }
    var sortAlphabetical by remember { mutableStateOf(false) }

    val categories = remember {
        listOf("همه") + GlossaryAndFaqContent.glossaryEntries.map { it.category }.distinct()
    }

    val filtered = remember(query, selectedCategory, sortAlphabetical) {
        val q = query.trim().lowercase()
        val list = GlossaryAndFaqContent.glossaryEntries.filter { entry ->
            val catOk = selectedCategory == "همه" || entry.category == selectedCategory
            val qOk = q.isEmpty() ||
                entry.termFa.lowercase().contains(q) ||
                entry.termEn.lowercase().contains(q) ||
                entry.definition.lowercase().contains(q)
            catOk && qOk
        }
        if (sortAlphabetical) list.sortedBy { it.termFa } else list
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("glossary_search_input"),
                placeholder = { Text("جست‌وجوی اصطلاح فارسی یا انگلیسی...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "جست‌وجو") },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "پاک کردن")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SubtleCyan,
                    unfocusedBorderColor = SurfaceStroke,
                    focusedContainerColor = CharcoalCard,
                    unfocusedContainerColor = CharcoalCard
                )
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    Surface(
                        modifier = Modifier
                            .height(48.dp)
                            .clickable { sortAlphabetical = !sortAlphabetical },
                        shape = RoundedCornerShape(12.dp),
                        color = if (sortAlphabetical) NeonPurple.copy(alpha = 0.22f) else CharcoalCard,
                        border = BorderStroke(1.dp, if (sortAlphabetical) NeonPurple else SurfaceStroke)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 12.dp)) {
                            Text(
                                if (sortAlphabetical) "مرتب‌سازی: الفبا ✓" else "مرتب‌سازی الفبایی",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (sortAlphabetical) NeonPurple else TextSecondary
                            )
                        }
                    }
                }
                items(categories) { cat ->
                    val active = selectedCategory == cat
                    Surface(
                        modifier = Modifier
                            .height(48.dp)
                            .clickable { selectedCategory = cat },
                        shape = RoundedCornerShape(12.dp),
                        color = if (active) SubtleCyan.copy(alpha = 0.2f) else CharcoalCard,
                        border = BorderStroke(1.dp, if (active) SubtleCyan else SurfaceStroke)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp)) {
                            Text(
                                cat,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (active) SubtleCyan else TextSecondary
                            )
                        }
                    }
                }
            }
        }

        if (filtered.isEmpty()) {
            item {
                EmptyStatePanel(
                    icon = Icons.Default.Search,
                    title = "اصطلاحی یافت نشد",
                    message = "کلمه کلیدی دیگری را در واژه‌نامه آفلاین امتحان کنید."
                )
            }
        } else {
            items(filtered, key = { it.id }) { entry ->
                LabCard(accentColor = SubtleCyan) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(entry.termFa, style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                            Text(PersianUtils.ltr(entry.termEn), style = MaterialTheme.typography.labelMedium, color = SubtleCyan)
                        }
                        TechPill(entry.category, ElectricBlue)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(entry.definition, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                    Spacer(Modifier.height(6.dp))
                    Text("نکته عملی: ${entry.practicalNote}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("قطعه مرتبط: ${entry.relatedComponent}", style = MaterialTheme.typography.labelSmall, color = NeonPurple)
                        if (entry.relatedLessonId != null) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = ElectricBlue.copy(alpha = 0.16f),
                                modifier = Modifier
                                    .clickable { onOpenLesson(entry.relatedLessonId) }
                            ) {
                                Text(
                                    "مشاهده درس ←",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ElectricBlue,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OfflineQaTabContent(onOpenLesson: (String) -> Unit) {
    var query by remember { mutableStateOf("") }
    var submittedQuery by remember { mutableStateOf("") }

    val results = remember(submittedQuery) {
        if (submittedQuery.isBlank()) GlossaryAndFaqContent.faqEntries
        else GlossaryAndFaqContent.searchOfflineFaq(submittedQuery)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            LabCard(accentColor = NeonPurple) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = NeonPurple, modifier = Modifier.size(20.dp))
                    Text(
                        "جست‌وجو در پایگاه دانش آفلاین (بدون هوش مصنوعی ابری)",
                        style = MaterialTheme.typography.labelMedium,
                        color = NeonPurple
                    )
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it; submittedQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("offline_qa_input"),
                    placeholder = { Text("مثلاً: چرا سیستم تصویر نمی‌دهد؟ یا تفاوت DDR4 و DDR5") },
                    leadingIcon = { Icon(Icons.Default.HelpOutline, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = ""; submittedQuery = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "پاک کردن")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NeonPurple,
                        unfocusedBorderColor = SurfaceStroke,
                        focusedContainerColor = CharcoalElevated,
                        unfocusedContainerColor = CharcoalElevated
                    )
                )
            }
        }

        if (results.isEmpty()) {
            item {
                EmptyStatePanel(
                    icon = Icons.Default.HelpOutline,
                    title = "پاسخی در پایگاه داده آفلاین یافت نشد",
                    message = "این برنامه کاملاً آفلاین است و به سرویس هوش مصنوعی آنلاین متصل نمی‌شود. لطفاً با کلیدواژه‌هایی مثل «رم»، «سوکت»، «کش»، «تصویر»، «بایوس» یا «خنک‌کننده» جست‌وجو کنید."
                )
            }
        } else {
            items(results, key = { it.id }) { faq ->
                LabCard(accentColor = ElectricBlue) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(faq.question, style = MaterialTheme.typography.titleMedium, color = TextPrimary, modifier = Modifier.weight(1f))
                        Spacer(Modifier.width(8.dp))
                        TechPill(faq.category, EmeraldSuccess)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(faq.answer, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    if (faq.relatedLessonId != null) {
                        Spacer(Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = NeonPurple.copy(alpha = 0.16f),
                            modifier = Modifier.clickable { onOpenLesson(faq.relatedLessonId) }
                        ) {
                            Text(
                                "مطالعه درس مرتبط ←",
                                style = MaterialTheme.typography.labelSmall,
                                color = NeonPurple,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MediaGuidesTabContent() {
    var activeGuide by remember { mutableStateOf<MediaGuide?>(null) }
    var stepIndex by remember { mutableIntStateOf(0) }

    val guide = activeGuide
    BackHandler(enabled = guide != null) {
        activeGuide = null
        stepIndex = 0
    }
    if (guide != null) {
        val step = guide.steps[stepIndex]
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                LabCard(highlighted = true, accentColor = ElectricBlue) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(guide.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary, modifier = Modifier.weight(1f))
                        IconButton(onClick = { activeGuide = null; stepIndex = 0 }) {
                            Icon(Icons.Default.Close, contentDescription = "بستن راهنما", tint = TextPrimary)
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    TechPill(
                        "اسلاید ${PersianUtils.formatNumber(stepIndex + 1)} از ${PersianUtils.formatNumber(guide.steps.size)} (بسته محلی)",
                        SubtleCyan
                    )
                    Spacer(Modifier.height(10.dp))
                    Image(
                        painter = painterResource(step.imageRes),
                        contentDescription = step.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(step.title, style = MaterialTheme.typography.titleLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text(step.caption, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AmberWarning.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, AmberWarning.copy(alpha = 0.4f))
                    ) {
                        Text(
                            "نکته عملی: ${step.tip}",
                            style = MaterialTheme.typography.bodySmall,
                            color = AmberWarning,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        NeonButton(
                            text = "قبلی",
                            icon = Icons.AutoMirrored.Filled.ArrowForward,
                            enabled = stepIndex > 0,
                            accent = SurfaceStroke,
                            onClick = { if (stepIndex > 0) stepIndex-- },
                            modifier = Modifier.weight(1f)
                        )
                        NeonButton(
                            text = if (stepIndex == guide.steps.lastIndex) "پایان آموزش" else "اسلاید بعدی",
                            icon = Icons.AutoMirrored.Filled.ArrowBack,
                            accent = ElectricBlue,
                            onClick = {
                                if (stepIndex < guide.steps.lastIndex) stepIndex++
                                else { activeGuide = null; stepIndex = 0 }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                LabCard(accentColor = AmberWarning) {
                    Text(
                        "این بخش شامل راهنماهای تصویری و اسلایدی ذخیره‌شده درون خود اپلیکیشن است تا بدون نیاز به استریم یا اینترنت روی همه گوشی‌ها اجرا شود.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
            items(LabsAndGamesContent.mediaGuides, key = { it.id }) { item ->
                LabCard(
                    highlighted = true,
                    accentColor = ElectricBlue,
                    onClick = { activeGuide = item; stepIndex = 0 },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                    ) {
                        Image(
                            painter = painterResource(item.coverRes),
                            contentDescription = item.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(DeepBlack.copy(alpha = 0.42f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = ElectricBlue.copy(alpha = 0.9f),
                                modifier = Modifier.size(54.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Default.PlayArrow, contentDescription = "شروع راهنما", tint = DeepBlack, modifier = Modifier.size(30.dp))
                                }
                            }
                        }
                    }
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            TechPill(item.category, ElectricBlue)
                            TechPill(item.durationLabel, SubtleCyan)
                        }
                        Text(item.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                        Text(item.description, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
            }
        }
    }
}
