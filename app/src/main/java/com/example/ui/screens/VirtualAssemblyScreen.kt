package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.LabsAndGamesContent
import com.example.data.model.AssemblyOption
import com.example.data.model.AssemblySlot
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

@Composable
fun VirtualAssemblyScreen(
    onBack: () -> Unit,
    onAssemblySuccess: (String) -> Unit
) {
    val slots = AssemblySlot.entries
    var currentStepIdx by remember { mutableIntStateOf(0) }
    val selectedParts = remember { mutableStateMapOf<AssemblySlot, AssemblyOption>() }
    var feedback by remember { mutableStateOf<Pair<Boolean, String>?>(null) }

    // Cable checklist for step 8
    var cable24Pin by remember { mutableStateOf(false) }
    var cable8PinCpu by remember { mutableStateOf(false) }
    var cablePcieGpu by remember { mutableStateOf(false) }
    var dualChannelChecked by remember { mutableStateOf(false) }

    var postResult by remember { mutableStateOf<Triple<Boolean, String, List<String>>?>(null) }
    var recordedSuccess by remember { mutableStateOf(false) }

    val currentSlot = slots[currentStepIdx]
    val optionsForStep = remember(currentSlot) {
        LabsAndGamesContent.assemblyCatalog.filter { it.slot == currentSlot }
    }

    fun resetAssembly() {
        currentStepIdx = 0
        selectedParts.clear()
        feedback = null
        cable24Pin = false
        cable8PinCpu = false
        cablePcieGpu = false
        dualChannelChecked = false
        postResult = null
        recordedSuccess = false
    }

    fun validateAndPick(option: AssemblyOption) {
        val mb = selectedParts[AssemblySlot.MOTHERBOARD]
        val cpu = selectedParts[AssemblySlot.CPU]
        val gpu = selectedParts[AssemblySlot.GPU]

        when (option.slot) {
            AssemblySlot.CPU -> {
                if (mb != null && option.socket != mb.socket) {
                    feedback = false to "ناسازگاری سوکت! مادربرد انتخابی دارای سوکت ${PersianUtils.ltr(mb.socket)} است اما این پردازنده سوکت ${PersianUtils.ltr(option.socket)} دارد. نصب اجباری باعث آسیب به پین‌ها می‌شود."
                    return
                }
            }
            AssemblySlot.RAM -> {
                if (mb != null && option.ramType != mb.ramType) {
                    feedback = false to "ناسازگاری نسل حافظه! مادربرد از ${PersianUtils.ltr(mb.ramType)} پشتیبانی می‌کند و ماژول ${PersianUtils.ltr(option.ramType)} به‌دلیل تفاوت شیار کلید نصب نمی‌شود."
                    return
                }
            }
            AssemblySlot.COOLER -> {
                if (cpu != null && option.wattage < cpu.wattage - 20) {
                    feedback = false to "هشدار حرارتی! توان پردازنده در Boost تا ${PersianUtils.formatNumber(cpu.wattage)}W می‌رسد ولی این خنک‌کننده برای حدود ${PersianUtils.formatNumber(option.wattage)}W مناسب است. احتمال Thermal Throttling بالا است."
                    return
                }
            }
            AssemblySlot.PSU -> {
                val estLoad = (cpu?.wattage ?: 100) + (gpu?.wattage ?: 150) + 120
                if (option.wattage < estLoad) {
                    feedback = false to "توان پاور ناکافی است! برآورد مصرف سیستم به همراه حاشیه ایمنی حدود ${PersianUtils.formatNumber(estLoad)}W است؛ پاور قوی‌تری انتخاب کنید."
                    return
                }
            }
            else -> Unit
        }

        selectedParts[option.slot] = option
        feedback = true to "انتخاب سازگار و صحیح! ${option.nameFa} در سیستم نصب شد."
    }

    fun runPostTest() {
        val issues = mutableListOf<String>()
        val mb = selectedParts[AssemblySlot.MOTHERBOARD]
        val cpu = selectedParts[AssemblySlot.CPU]
        val ram = selectedParts[AssemblySlot.RAM]
        val cooler = selectedParts[AssemblySlot.COOLER]
        val storage = selectedParts[AssemblySlot.STORAGE]
        val gpu = selectedParts[AssemblySlot.GPU]
        val psu = selectedParts[AssemblySlot.PSU]

        if (mb == null) issues += "مادربرد انتخاب نشده است."
        if (cpu == null) issues += "پردازنده نصب نشده است."
        if (ram == null) issues += "حافظه رم نصب نشده است."
        if (cooler == null) issues += "خنک‌کننده پردازنده نصب نشده است."
        if (storage == null) issues += "درایو ذخیره‌سازی نصب نشده است."
        if (gpu == null) issues += "کارت گرافیک نصب نشده است."
        if (psu == null) issues += "منبع تغذیه انتخاب نشده است."
        if (!cable24Pin) issues += "کابل برق ۲۴ پین ATX مادربرد متصل نشده است."
        if (!cable8PinCpu) issues += "کابل برق ۸ پین EPS پردازنده متصل نشده است."
        if (!cablePcieGpu) issues += "کابل برق PCIe کارت گرافیک متصل نشده است."
        if (!dualChannelChecked) issues += "چیدمان دوکاناله رم (A2 و B2) تأیید نشده است."

        if (issues.isEmpty()) {
            val summary = "${mb?.nameEn} + ${cpu?.nameEn} + ${ram?.ramType}"
            postResult = Triple(true, "تست POST با موفقیت کامل انجام شد! تمام قطعات سازگار هستند و سیستم آماده ورود به BIOS و نصب سیستم‌عامل است.", emptyList())
            if (!recordedSuccess) {
                recordedSuccess = true
                onAssemblySuccess(summary)
            }
        } else {
            postResult = Triple(false, "سیستم در مرحله POST متوقف شد. لطفاً موارد زیر را برطرف کنید:", issues)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepBlack)
    ) {
        ScreenHeader(
            title = "مونتاژ مجازی سیستم",
            subtitle = "مرحله ${PersianUtils.formatNumber(currentStepIdx + 1)} از ${PersianUtils.formatNumber(slots.size)} • اعتبارسنجی واقعی سازگاری",
            onBack = onBack,
            trailing = {
                IconButton(onClick = { resetAssembly() }, modifier = Modifier.testTag("assembly_reset_btn")) {
                    Icon(Icons.Default.Refresh, contentDescription = "شروع مجدد", tint = SubtleCyan)
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Disclaimer
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = AmberWarning.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, AmberWarning.copy(alpha = 0.35f))
                ) {
                    Text(
                        "توجه آموزشی: این شبیه‌ساز برای یادگیری اصول سازگاری و ترتیب مونتاژ طراحی شده است و جایگزین کار عملی و بررسی فیزیکی قطعات واقعی نیست.",
                        style = MaterialTheme.typography.bodySmall,
                        color = AmberWarning,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            // Progress Bar
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    LinearProgressIndicator(
                        progress = { (currentStepIdx + 1).toFloat() / slots.size },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = SubtleCyan,
                        trackColor = CharcoalElevated
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        slots.forEachIndexed { idx, slot ->
                            val done = if (slot == AssemblySlot.CABLES) postResult?.first == true else selectedParts.containsKey(slot)
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .size(32.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        when {
                                            idx == currentStepIdx -> NeonPurple
                                            done -> EmeraldSuccess.copy(alpha = 0.3f)
                                            else -> CharcoalElevated
                                        }
                                    )
                                    .clickable {
                                        currentStepIdx = idx
                                        feedback = null
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    PersianUtils.formatNumber(idx + 1),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (idx == currentStepIdx) DeepBlack else TextPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Active Step Header Card
            item {
                LabCard(highlighted = true, accentColor = NeonPurple) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Build, contentDescription = null, tint = NeonPurple)
                        Text(
                            "مرحله ${PersianUtils.formatNumber(currentSlot.step)}: ${currentSlot.titleFa}",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(currentSlot.instruction, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
            }

            if (currentSlot == AssemblySlot.CABLES) {
                item {
                    LabCard(accentColor = ElectricBlue) {
                        Text("چک‌لیست اتصالات نهایی برق و چیدمان", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Spacer(Modifier.height(8.dp))
                        CableRow("اتصال کابل ۲۴ پین ATX به لبه راست مادربرد", cable24Pin) { cable24Pin = it }
                        CableRow("اتصال کابل ۸ پین EPS (تغذیه CPU) در بالا سمت چپ", cable8PinCpu) { cable8PinCpu = it }
                        CableRow("اتصال کابل برق PCIe به کارت گرافیک مجزا", cablePcieGpu) { cablePcieGpu = it }
                        CableRow("تأیید نصب رم در اسلات‌های دوکاناله A2 و B2", dualChannelChecked) { dualChannelChecked = it }
                        Spacer(Modifier.height(12.dp))
                        NeonButton(
                            text = "فشردن دکمه پاور و اجرای تست POST",
                            icon = Icons.Default.PowerSettingsNew,
                            accent = EmeraldSuccess,
                            testTag = "run_post_test_btn",
                            onClick = { runPostTest() },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            } else {
                items(optionsForStep, key = { it.id }) { opt ->
                    val isSelected = selectedParts[currentSlot]?.id == opt.id
                    LabCard(
                        highlighted = isSelected,
                        accentColor = if (isSelected) EmeraldSuccess else ElectricBlue,
                        onClick = { validateAndPick(opt) },
                        modifier = Modifier.testTag("assembly_opt_${opt.id}")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(opt.nameFa, style = MaterialTheme.typography.titleMedium, color = TextPrimary, fontWeight = FontWeight.Bold)
                                Text(opt.description, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                            if (isSelected) {
                                Icon(Icons.Default.CheckCircle, contentDescription = "انتخاب شده", tint = EmeraldSuccess)
                            }
                        }
                        Spacer(Modifier.height(6.dp))
                        TechPill(opt.specsTag, SubtleCyan)
                    }
                }
            }

            // Compatibility Feedback
            feedback?.let { (ok, msg) ->
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = (if (ok) EmeraldSuccess else RoseError).copy(alpha = 0.14f),
                        border = BorderStroke(1.2.dp, if (ok) EmeraldSuccess else RoseError)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                if (ok) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
                                contentDescription = null,
                                tint = if (ok) EmeraldSuccess else RoseError
                            )
                            Text(msg, style = MaterialTheme.typography.bodySmall, color = TextPrimary)
                        }
                    }
                }
            }

            // POST Test Result
            postResult?.let { (ok, msg, issues) ->
                item {
                    LabCard(highlighted = true, accentColor = if (ok) EmeraldSuccess else RoseError) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(
                                if (ok) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
                                contentDescription = null,
                                tint = if (ok) EmeraldSuccess else RoseError
                            )
                            Text(
                                if (ok) "سیستم با موفقیت بوت شد (POST OK)" else "خطا در راه‌اندازی اولیه",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (ok) EmeraldSuccess else RoseError,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(msg, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                        issues.forEach { issue ->
                            Text("• $issue", style = MaterialTheme.typography.bodySmall, color = RoseError, modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                }
            }

            // Prev / Next Controls
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    NeonButton(
                        text = "مرحله قبل",
                        accent = SurfaceStroke,
                        enabled = currentStepIdx > 0,
                        onClick = { currentStepIdx--; feedback = null },
                        modifier = Modifier.weight(1f)
                    )
                    NeonButton(
                        text = if (currentStepIdx == slots.lastIndex) "تست مجدد POST" else "مرحله بعد",
                        accent = NeonPurple,
                        enabled = currentStepIdx == slots.lastIndex || selectedParts.containsKey(currentSlot),
                        onClick = {
                            if (currentStepIdx < slots.lastIndex) {
                                currentStepIdx++
                                feedback = null
                            } else {
                                runPostTest()
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Current Build Summary
            if (selectedParts.isNotEmpty()) {
                item {
                    LabCard(accentColor = SubtleCyan) {
                        Text("لیست قطعات انتخاب‌شده تاکنون", style = MaterialTheme.typography.titleSmall, color = SubtleCyan)
                        Spacer(Modifier.height(6.dp))
                        AssemblySlot.entries.filter { it != AssemblySlot.CABLES }.forEach { slot ->
                            val picked = selectedParts[slot]
                            Text(
                                "${slot.titleFa}: ${picked?.nameFa ?: "انتخاب نشده"}",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (picked != null) TextPrimary else TextSecondary
                            )
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun CableRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(checkedColor = EmeraldSuccess, uncheckedColor = TextSecondary)
        )
        Text(label, style = MaterialTheme.typography.bodyMedium, color = TextPrimary, modifier = Modifier.weight(1f))
    }
}
