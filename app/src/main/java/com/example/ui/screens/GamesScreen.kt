package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Cable
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.ImageSearch
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.LabsAndGamesContent
import com.example.ui.components.LabCard
import com.example.ui.components.NeonButton
import com.example.ui.components.ScreenHeader
import com.example.ui.components.TechPill
import com.example.ui.theme.AmberWarning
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

private enum class MiniGame { MENU, IDENTIFY, MOTHERBOARD_MAP, CONNECT_PARTS, ERROR_FINDER }

@Composable
fun GamesScreen(
    onBack: () -> Unit,
    onOpenAssemblyGame: () -> Unit,
    onGameWon: (String, Int) -> Unit
) {
    var activeGame by remember { mutableStateOf(MiniGame.MENU) }

    BackHandler(enabled = activeGame != MiniGame.MENU) {
        activeGame = MiniGame.MENU
    }

    when (activeGame) {
        MiniGame.MENU -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(DeepBlack)
            ) {
                ScreenHeader(
                    title = "بازی‌های آموزشی",
                    subtitle = "۵ بازی تعاملی و کاملاً آفلاین برای تثبیت یادگیری",
                    onBack = onBack
                )
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        GameMenuCard(
                            title = "بازی ۱: تشخیص سخت‌افزار",
                            subtitle = "تصویر و مشخصات فنی قطعه را ببینید و نام صحیح را انتخاب کنید.",
                            badge = "+۴۰ XP",
                            icon = Icons.Default.ImageSearch,
                            accent = NeonPurple,
                            tag = "game_card_identify"
                        ) { activeGame = MiniGame.IDENTIFY }
                    }
                    item {
                        GameMenuCard(
                            title = "بازی ۲: شناخت اجزای مادربرد",
                            subtitle = "روی تصویر واقعی مادربرد دقیقاً محل سوکت، رم، چیپست، PCIe، I/O و SATA را لمس کنید.",
                            badge = "+۵۰ XP",
                            icon = Icons.Default.Memory,
                            accent = ElectricBlue,
                            tag = "game_card_mb_map"
                        ) { activeGame = MiniGame.MOTHERBOARD_MAP }
                    }
                    item {
                        GameMenuCard(
                            title = "بازی ۳: اتصال قطعات",
                            subtitle = "هر قطعه را به جایگاه صحیح آن روی مادربرد یا پاور متصل کنید.",
                            badge = "+۴۵ XP",
                            icon = Icons.Default.Cable,
                            accent = SubtleCyan,
                            tag = "game_card_connect"
                        ) { activeGame = MiniGame.CONNECT_PARTS }
                    }
                    item {
                        GameMenuCard(
                            title = "بازی ۴: مونتاژ مجازی کامپیوتر",
                            subtitle = "انتخاب مادربرد تا تست POST در چالش ۸ مرحله‌ای اسمبل سیستم.",
                            badge = "+۸۰ XP",
                            icon = Icons.Default.Build,
                            accent = EmeraldSuccess,
                            tag = "game_card_assembly"
                        ) { onOpenAssemblyGame() }
                    }
                    item {
                        GameMenuCard(
                            title = "بازی ۵: خطایاب سیستم",
                            subtitle = "یک پیکربندی پر از اشتباهات رایج را بررسی کنید و تمام خطاها را پیدا کنید.",
                            badge = "+۵۰ XP",
                            icon = Icons.Default.Search,
                            accent = RoseError,
                            tag = "game_card_error_finder"
                        ) { activeGame = MiniGame.ERROR_FINDER }
                    }
                    item { Spacer(Modifier.height(16.dp)) }
                }
            }
        }
        MiniGame.IDENTIFY -> IdentifyHardwareGame(
            onBack = { activeGame = MiniGame.MENU },
            onWon = { onGameWon("تشخیص سخت‌افزار", 40) }
        )
        MiniGame.MOTHERBOARD_MAP -> MotherboardHotspotGame(
            onBack = { activeGame = MiniGame.MENU },
            onWon = { onGameWon("شناخت اجزای مادربرد", 50) }
        )
        MiniGame.CONNECT_PARTS -> ConnectPartsGame(
            onBack = { activeGame = MiniGame.MENU },
            onWon = { onGameWon("اتصال قطعات", 45) }
        )
        MiniGame.ERROR_FINDER -> ErrorFinderGame(
            onBack = { activeGame = MiniGame.MENU },
            onWon = { onGameWon("خطایاب سیستم", 50) }
        )
    }
}

@Composable
private fun GameMenuCard(
    title: String,
    subtitle: String,
    badge: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    tag: String,
    onClick: () -> Unit
) {
    LabCard(
        highlighted = true,
        accentColor = accent,
        onClick = onClick,
        modifier = Modifier.testTag(tag)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accent.copy(alpha = 0.18f))
                    .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(26.dp))
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
            TechPill(badge, accent)
        }
    }
}

private data class IdentifyRound(
    @DrawableRes val imageRes: Int,
    val clue: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

@Composable
private fun IdentifyHardwareGame(onBack: () -> Unit, onWon: () -> Unit) {
    val rounds = remember {
        listOf(
            IdentifyRound(
                R.drawable.img_cpu_chip,
                "روی سطح آن پخش‌کننده حرارت فلزی (IHS) قرار دارد و زیر آن نقاط تماس طلایی دیده می‌شود.",
                listOf("کارت شبکه", "پردازنده (CPU)", "منبع تغذیه (PSU)", "هارد دیسک"),
                1,
                "این قطعه پردازنده مرکزی (CPU) با طراحی LGA است."
            ),
            IdentifyRound(
                R.drawable.img_motherboard_top,
                "برد مدار چاپی اصلی شامل سوکت CPU، بانک‌های رم، چیپست و اسلات‌های PCIe.",
                listOf("مادربرد (Motherboard)", "خنک‌کننده مایع", "ماژول رم DDR5", "کیس ATX"),
                0,
                "مادربرد تمام قطعات را از طریق گذرگاه‌های داخلی به هم متصل می‌کند."
            ),
            IdentifyRound(
                R.drawable.img_pc_internals,
                "مجموعه کامل قطعات شامل پاور در پایین، کارت گرافیک افقی، خنک‌کننده برجی و رم‌ها.",
                listOf("یک کارت گرافیک تنها", "نمای داخلی کیس اسمبل‌شده", "صفحه نمایش لمسی", "باتری CMOS"),
                1,
                "این تصویر نمای برش‌خورده یک کامپیوتر دسکتاپ مونتاژشده است."
            ),
            IdentifyRound(
                R.drawable.img_hero_lab,
                "هیت‌سینک بزرگ آلومینیومی همراه با فن نورپردازی‌شده روی سوکت پردازنده.",
                listOf("بانک حافظه DIMM", "درگاه SATA", "سیستم خنک‌کننده CPU", "پورت شبکه RJ45"),
                2,
                "خنک‌کننده برجی گرمای تولیدی CPU را جذب و به جریان هوای کیس منتقل می‌کند."
            )
        )
    }

    var idx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var chosen by remember { mutableIntStateOf(-1) }
    var finished by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
        ScreenHeader(
            title = "تشخیص سخت‌افزار",
            subtitle = if (finished) "پایان بازی" else "مرحله ${PersianUtils.formatNumber(idx + 1)} از ${PersianUtils.formatNumber(rounds.size)}",
            onBack = onBack
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (finished) {
                item {
                    LabCard(highlighted = true, accentColor = EmeraldSuccess) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Default.SportsEsports, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(48.dp))
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "امتیاز شما: ${PersianUtils.formatNumber(score)} از ${PersianUtils.formatNumber(rounds.size)}",
                                style = MaterialTheme.typography.headlineSmall,
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(10.dp))
                            NeonButton("بازگشت به منوی بازی‌ها", onClick = onBack, accent = EmeraldSuccess, modifier = Modifier.fillMaxWidth())
                        }
                    }
                }
            } else {
                val r = rounds[idx]
                item {
                    Image(
                        painter = painterResource(r.imageRes),
                        contentDescription = "تصویر قطعه سخت‌افزاری",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .border(1.dp, NeonPurple.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                    )
                }
                item {
                    LabCard(accentColor = NeonPurple) {
                        Text("سرنخ: ${r.clue}", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                    }
                }
                items(r.options.withIndex().toList()) { (optIdx, label) ->
                    val answered = chosen != -1
                    val col = when {
                        answered && optIdx == r.correctIndex -> EmeraldSuccess
                        answered && optIdx == chosen -> RoseError
                        else -> SurfaceStroke
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !answered) {
                                chosen = optIdx
                                if (optIdx == r.correctIndex) score++
                            },
                        shape = RoundedCornerShape(14.dp),
                        color = col.copy(alpha = if (answered && (optIdx == r.correctIndex || optIdx == chosen)) 0.2f else 0.06f),
                        border = BorderStroke(1.2.dp, col)
                    ) {
                        Text(label, style = MaterialTheme.typography.bodyLarge, color = TextPrimary, modifier = Modifier.padding(14.dp))
                    }
                }
                if (chosen != -1) {
                    item {
                        LabCard(accentColor = if (chosen == r.correctIndex) EmeraldSuccess else RoseError) {
                            Text(r.explanation, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                            Spacer(Modifier.height(10.dp))
                            NeonButton(
                                text = if (idx == rounds.lastIndex) "مشاهده نتیجه" else "سوال بعدی",
                                accent = ElectricBlue,
                                onClick = {
                                    if (idx < rounds.lastIndex) {
                                        idx++
                                        chosen = -1
                                    } else {
                                        finished = true
                                        if (score >= rounds.size / 2) onWon()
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

@Composable
private fun MotherboardHotspotGame(onBack: () -> Unit, onWon: () -> Unit) {
    val hotspots = LabsAndGamesContent.motherboardHotspots
    var targetIdx by remember { mutableIntStateOf(0) }
    val foundIds = remember { mutableStateListOf<String>() }
    var feedback by remember { mutableStateOf<Pair<Boolean, String>?>(null) }
    var completed by remember { mutableStateOf(false) }

    val target = hotspots[targetIdx]

    Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
        ScreenHeader(
            title = "شناخت اجزای مادربرد",
            subtitle = "${PersianUtils.formatNumber(foundIds.size)} از ${PersianUtils.formatNumber(hotspots.size)} بخش پیدا شده",
            onBack = onBack
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!completed) {
                item {
                    LabCard(highlighted = true, accentColor = ElectricBlue) {
                        Text("این بخش را روی مادربرد پیدا و لمس کنید:", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        Text(
                            PersianUtils.biLabel(target.nameFa, target.nameEn),
                            style = MaterialTheme.typography.titleLarge,
                            color = SubtleCyan,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text("راهنما: ${target.hint}", style = MaterialTheme.typography.bodySmall, color = AmberWarning)
                    }
                }
            } else {
                item {
                    LabCard(highlighted = true, accentColor = EmeraldSuccess) {
                        Text("عالی! تمام ۶ بخش اصلی مادربرد را با دقت شناسایی کردید.", style = MaterialTheme.typography.titleMedium, color = EmeraldSuccess, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        NeonButton("بازگشت به بازی‌ها", onClick = onBack, accent = EmeraldSuccess, modifier = Modifier.fillMaxWidth())
                    }
                }
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f / 3f)
                        .clip(RoundedCornerShape(18.dp))
                        .border(1.5.dp, ElectricBlue.copy(alpha = 0.6f), RoundedCornerShape(18.dp))
                        .pointerInput(targetIdx, completed) {
                            detectTapGestures { offset ->
                                if (completed) return@detectTapGestures
                                val nx = offset.x / size.width.toFloat()
                                val ny = offset.y / size.height.toFloat()
                                val pad = 0.045f
                                if (nx in (target.left - pad)..(target.right + pad) &&
                                    ny in (target.top - pad)..(target.bottom + pad)
                                ) {
                                    foundIds += target.id
                                    feedback = true to "دقیقاً درست بود! ${target.explanation}"
                                    if (targetIdx < hotspots.lastIndex) {
                                        targetIdx++
                                    } else {
                                        completed = true
                                        onWon()
                                    }
                                } else {
                                    val touchedOther = hotspots.find {
                                        nx in it.left..it.right && ny in it.top..it.bottom
                                    }
                                    feedback = false to if (touchedOther != null) {
                                        "اینجا «${touchedOther.nameFa}» است! دنبال «${target.nameFa}» بگردید."
                                    } else {
                                        "نزدیک نشد! راهنما را بخوانید و دقیق‌تر روی ${target.nameFa} بزنید."
                                    }
                                }
                            }
                        }
                        .testTag("motherboard_hotspot_image")
                ) {
                    Image(
                        painter = painterResource(R.drawable.img_motherboard_top),
                        contentDescription = "نقشه تعاملی مادربرد",
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.fillMaxSize()
                    )
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        hotspots.forEach { hs ->
                            if (hs.id in foundIds) {
                                val topLeft = Offset(hs.left * size.width, hs.top * size.height)
                                val rectSize = Size((hs.right - hs.left) * size.width, (hs.bottom - hs.top) * size.height)
                                drawRect(EmeraldSuccess.copy(alpha = 0.25f), topLeft, rectSize)
                                drawRect(EmeraldSuccess, topLeft, rectSize, style = Stroke(width = 3.5f))
                            }
                        }
                    }
                }
            }

            feedback?.let { (ok, msg) ->
                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = (if (ok) EmeraldSuccess else RoseError).copy(alpha = 0.16f),
                        border = BorderStroke(1.dp, if (ok) EmeraldSuccess else RoseError)
                    ) {
                        Text(msg, style = MaterialTheme.typography.bodyMedium, color = TextPrimary, modifier = Modifier.padding(12.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun ConnectPartsGame(onBack: () -> Unit, onWon: () -> Unit) {
    val pairs = remember {
        listOf(
            "پردازنده (CPU)" to "سوکت پردازنده (LGA / AM5)",
            "ماژول رم (DDR5)" to "بانک‌های حافظه (A2 و B2)",
            "کارت گرافیک (GPU)" to "بالاترین اسلات PCIe x16",
            "حافظه M.2 NVMe" to "درگاه فشرده M.2 روی برد",
            "کابل نمایشگر (HDMI)" to "پورت خروجی خود کارت گرافیک"
        )
    }
    val shuffledTargets = remember { pairs.map { it.second }.shuffled() }
    val matched = remember { mutableStateMapOf<String, String>() }
    var selectedPart by remember { mutableStateOf<String?>(null) }
    var feedback by remember { mutableStateOf<Pair<Boolean, String>?>(null) }
    var won by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
        ScreenHeader(
            title = "اتصال قطعات به جایگاه صحیح",
            subtitle = "ابتدا یک قطعه و سپس محل نصب درست آن را لمس کنید",
            onBack = onBack
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (won) {
                item {
                    LabCard(highlighted = true, accentColor = EmeraldSuccess) {
                        Text("آفرین! تمام ۵ قطعه را به محل صحیح متصل کردید.", style = MaterialTheme.typography.titleMedium, color = EmeraldSuccess, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        NeonButton("بازگشت به بازی‌ها", onClick = onBack, accent = EmeraldSuccess, modifier = Modifier.fillMaxWidth())
                    }
                }
            }
            item {
                Text("۱) قطعه سخت‌افزاری:", style = MaterialTheme.typography.titleSmall, color = NeonPurple)
            }
            items(pairs) { (part, _) ->
                val done = matched.containsKey(part)
                val selected = selectedPart == part
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = !done) { selectedPart = part },
                    shape = RoundedCornerShape(12.dp),
                    color = when {
                        done -> EmeraldSuccess.copy(alpha = 0.16f)
                        selected -> NeonPurple.copy(alpha = 0.25f)
                        else -> CharcoalElevated
                    },
                    border = BorderStroke(1.2.dp, when {
                        done -> EmeraldSuccess
                        selected -> NeonPurple
                        else -> SurfaceStroke
                    })
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(part, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                        if (done) Text("✓ ${matched[part]}", style = MaterialTheme.typography.labelSmall, color = EmeraldSuccess)
                    }
                }
            }
            item {
                Spacer(Modifier.height(4.dp))
                Text("۲) جایگاه / پورت هدف:", style = MaterialTheme.typography.titleSmall, color = SubtleCyan)
            }
            items(shuffledTargets) { target ->
                val alreadyUsed = matched.values.contains(target)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = !alreadyUsed && selectedPart != null) {
                            val sp = selectedPart ?: return@clickable
                            val correctTarget = pairs.find { it.first == sp }?.second
                            if (correctTarget == target) {
                                matched[sp] = target
                                feedback = true to "اتصال صحیح: $sp ← $target"
                                selectedPart = null
                                if (matched.size == pairs.size && !won) {
                                    won = true
                                    onWon()
                                }
                            } else {
                                feedback = false to "اشتباه! $sp به $target متصل نمی‌شود."
                            }
                        },
                    shape = RoundedCornerShape(12.dp),
                    color = if (alreadyUsed) EmeraldSuccess.copy(alpha = 0.1f) else SubtleCyan.copy(alpha = 0.1f),
                    border = BorderStroke(1.dp, if (alreadyUsed) EmeraldSuccess else SubtleCyan.copy(alpha = 0.5f))
                ) {
                    Text(target, style = MaterialTheme.typography.bodyMedium, color = if (alreadyUsed) EmeraldSuccess else TextPrimary, modifier = Modifier.padding(12.dp))
                }
            }
            feedback?.let { (ok, msg) ->
                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = (if (ok) EmeraldSuccess else RoseError).copy(alpha = 0.15f)
                    ) {
                        Text(msg, style = MaterialTheme.typography.bodySmall, color = TextPrimary, modifier = Modifier.padding(12.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun ErrorFinderGame(onBack: () -> Unit, onWon: () -> Unit) {
    val cases = LabsAndGamesContent.errorFinderCases
    var caseIdx by remember { mutableIntStateOf(0) }
    val selectedIds = remember { mutableStateListOf<String>() }
    var checked by remember { mutableStateOf(false) }

    val current = cases[caseIdx]
    val totalErrors = current.items.count { it.isError }
    val foundErrors = current.items.count { it.isError && it.id in selectedIds }
    val falseAlarms = current.items.count { !it.isError && it.id in selectedIds }

    Column(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
        ScreenHeader(
            title = "خطایاب سیستم",
            subtitle = current.title,
            onBack = onBack
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                LabCard(accentColor = RoseError) {
                    Text(
                        "همه مواردی را که ایراد فنی یا ناسازگاری دارند انتخاب کنید (تعداد خطاها: ${PersianUtils.formatNumber(totalErrors)} مورد).",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary
                    )
                }
            }
            items(current.items, key = { it.id }) { item ->
                val isSelected = item.id in selectedIds
                val borderCol = when {
                    checked && item.isError -> EmeraldSuccess
                    checked && isSelected && !item.isError -> RoseError
                    isSelected -> AmberWarning
                    else -> SurfaceStroke
                }
                LabCard(
                    highlighted = isSelected || (checked && item.isError),
                    accentColor = borderCol,
                    onClick = {
                        if (!checked) {
                            if (isSelected) selectedIds.remove(item.id) else selectedIds.add(item.id)
                        }
                    }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(
                            imageVector = when {
                                checked && item.isError -> Icons.Default.ErrorOutline
                                checked -> Icons.Default.CheckCircle
                                isSelected -> Icons.Default.ErrorOutline
                                else -> Icons.Default.CheckCircle
                            },
                            contentDescription = null,
                            tint = borderCol,
                            modifier = Modifier.size(20.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(item.label, style = MaterialTheme.typography.titleSmall, color = TextPrimary, fontWeight = FontWeight.Bold)
                            Text(item.detail, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                    }
                    if (checked) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = if (item.isError) "اصلاح: ${item.correction}" else "وضعیت: ${item.correction}",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (item.isError) AmberWarning else EmeraldSuccess
                        )
                    }
                }
            }
            item {
                NeonButton(
                    text = if (checked) {
                        if (caseIdx < cases.lastIndex) "پرونده بعدی" else "بازگشت به منوی بازی‌ها"
                    } else "بررسی خطاهای انتخاب‌شده",
                    accent = if (checked) ElectricBlue else RoseError,
                    enabled = selectedIds.isNotEmpty() || checked,
                    onClick = {
                        if (!checked) {
                            checked = true
                            if (foundErrors == totalErrors && falseAlarms == 0) {
                                onWon()
                            }
                        } else if (caseIdx < cases.lastIndex) {
                            caseIdx++
                            selectedIds.clear()
                            checked = false
                        } else {
                            onBack()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (checked) {
                item {
                    LabCard(accentColor = if (foundErrors == totalErrors && falseAlarms == 0) EmeraldSuccess else AmberWarning) {
                        Text(
                            "یافته‌شده: ${PersianUtils.formatNumber(foundErrors)} از ${PersianUtils.formatNumber(totalErrors)} خطا | انتخاب اشتباه: ${PersianUtils.formatNumber(falseAlarms)}",
                            style = MaterialTheme.typography.titleSmall,
                            color = TextPrimary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(current.summaryExplanation, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
            }
        }
    }
}
