package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.material.icons.filled.DoorSliding
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.LabsAndGamesContent
import com.example.data.model.LabComponent3D
import com.example.ui.components.LabCard
import com.example.ui.components.NeonButton
import com.example.ui.components.ScreenHeader
import com.example.ui.components.TechPill
import com.example.ui.theme.CharcoalCard
import com.example.ui.theme.DeepBlack
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.SubtleCyan
import com.example.ui.theme.SurfaceStroke
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.utils.PersianUtils
import kotlin.math.cos
import kotlin.math.sin

private data class Vec3(val x: Float, val y: Float, val z: Float)
private data class ProjectedBox(
    val comp: LabComponent3D,
    val center2D: Offset,
    val avgDepth: Float,
    val minX: Float,
    val maxX: Float,
    val minY: Float,
    val maxY: Float,
    val vertices2D: List<Offset>,
    val verticesZ: List<Float>
)

private val BoxFaces = listOf(
    intArrayOf(0, 1, 2, 3), // Back (-z)
    intArrayOf(4, 5, 6, 7), // Front (+z)
    intArrayOf(0, 4, 7, 3), // Left (-x)
    intArrayOf(1, 5, 6, 2), // Right (+x)
    intArrayOf(3, 2, 6, 7), // Top (+y)
    intArrayOf(0, 1, 5, 4)  // Bottom (-y)
)

private val FaceShade = floatArrayOf(0.55f, 1.0f, 0.72f, 0.85f, 1.15f, 0.62f)

@Composable
fun Lab3DScreen(
    onBack: () -> Unit,
    onOpenLesson: (String) -> Unit
) {
    val components = LabsAndGamesContent.labComponents3D
    var yawDeg by remember { mutableFloatStateOf(-30f) }
    var pitchDeg by remember { mutableFloatStateOf(18f) }
    var zoom by remember { mutableFloatStateOf(1.0f) }
    var explodeTarget by remember { mutableFloatStateOf(0f) }
    var caseOpen by remember { mutableStateOf(true) }
    var selectedId by remember { mutableStateOf("motherboard") }
    var showConnections by remember { mutableStateOf(true) }

    val explode by animateFloatAsState(
        targetValue = explodeTarget,
        animationSpec = spring(stiffness = 260f),
        label = "explode3D"
    )

    val glassOpenFactor by animateFloatAsState(
        targetValue = if (caseOpen) 1f else 0f,
        animationSpec = spring(stiffness = 220f),
        label = "glassOpen"
    )

    val infinite = rememberInfiniteTransition(label = "fanSpin")
    val fanAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(2200, easing = LinearEasing)),
        label = "fanAngle"
    )

    val selected = components.find { it.id == selectedId } ?: components.first()

    // Cached bounding boxes for tap hit-testing
    var lastProjected by remember { mutableStateOf<List<ProjectedBox>>(emptyList()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepBlack)
    ) {
        ScreenHeader(
            title = "آزمایشگاه سه‌بعدی",
            subtitle = "چرخش لمسی، بزرگ‌نمایی، نمای انفجاری و باز کردن کیس",
            onBack = onBack,
            trailing = {
                IconButton(
                    onClick = {
                        yawDeg = -30f
                        pitchDeg = 18f
                        zoom = 1.0f
                        explodeTarget = 0f
                        caseOpen = true
                    },
                    modifier = Modifier.testTag("lab3d_reset_btn")
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "بازنشانی زاویه", tint = SubtleCyan)
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Interactive 3D Viewport
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(330.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.radialGradient(
                                listOf(Color(0xFF1A1533), Color(0xFF0A0B14), DeepBlack)
                            )
                        )
                        .border(BorderStroke(1.2.dp, NeonPurple.copy(alpha = 0.55f)), RoundedCornerShape(24.dp))
                        .pointerInput(Unit) {
                            detectDragGestures { change, dragAmount ->
                                change.consume()
                                yawDeg = (yawDeg + dragAmount.x * 0.45f).coerceIn(-180f, 180f)
                                pitchDeg = (pitchDeg + dragAmount.y * 0.35f).coerceIn(-65f, 65f)
                            }
                        }
                        .pointerInput(Unit) {
                            detectTapGestures { pos ->
                                // Hit-test front-most component first (excluding outer case unless nothing else matched)
                                val hit = lastProjected
                                    .asReversed()
                                    .firstOrNull { box ->
                                        box.comp.id != "case" &&
                                            pos.x in (box.minX - 10f)..(box.maxX + 10f) &&
                                            pos.y in (box.minY - 10f)..(box.maxY + 10f)
                                    } ?: lastProjected.firstOrNull { it.comp.id == "case" }
                                if (hit != null) {
                                    selectedId = hit.comp.id
                                }
                            }
                        }
                        .testTag("lab3d_canvas")
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val baseScale = size.minDimension * 0.34f * zoom
                        val yaw = Math.toRadians(yawDeg.toDouble()).toFloat()
                        val pitch = Math.toRadians(pitchDeg.toDouble()).toFloat()
                        val cy = cos(yaw); val sy = sin(yaw)
                        val cp = cos(pitch); val sp = sin(pitch)

                        fun project(v: Vec3): Pair<Offset, Float> {
                            // Rotate around Y (yaw)
                            val x1 = v.x * cy - v.z * sy
                            val z1 = v.x * sy + v.z * cy
                            // Rotate around X (pitch)
                            val y2 = v.y * cp - z1 * sp
                            val z2 = v.y * sp + z1 * cp
                            val perspective = 4.2f / (4.2f - z2)
                            return Offset(
                                center.x + x1 * baseScale * perspective,
                                center.y - y2 * baseScale * perspective
                            ) to z2
                        }

                        // Subtle 3D floor grid
                        val gridColor = ElectricBlue.copy(alpha = 0.14f)
                        for (g in -3..3) {
                            val t = g * 0.45f
                            val (p1, _) = project(Vec3(-1.4f, -1.05f, t))
                            val (p2, _) = project(Vec3(1.4f, -1.05f, t))
                            drawLine(gridColor, p1, p2, strokeWidth = 1f)
                            val (p3, _) = project(Vec3(t, -1.05f, -1.35f))
                            val (p4, _) = project(Vec3(t, -1.05f, 1.35f))
                            drawLine(gridColor, p3, p4, strokeWidth = 1f)
                        }

                        // Build projected boxes for all components
                        val boxes = components.map { c ->
                            val ox = c.cx + c.ex * explode
                            val oy = c.cy + c.ey * explode
                            val oz = c.cz + c.ez * explode
                            val hw = c.w / 2f; val hh = c.h / 2f; val hd = c.d / 2f
                            val corners = listOf(
                                Vec3(ox - hw, oy - hh, oz - hd),
                                Vec3(ox + hw, oy - hh, oz - hd),
                                Vec3(ox + hw, oy + hh, oz - hd),
                                Vec3(ox - hw, oy + hh, oz - hd),
                                Vec3(ox - hw, oy - hh, oz + hd),
                                Vec3(ox + hw, oy - hh, oz + hd),
                                Vec3(ox + hw, oy + hh, oz + hd),
                                Vec3(ox - hw, oy + hh, oz + hd)
                            )
                            val proj = corners.map { project(it) }
                            val pts = proj.map { it.first }
                            val zs = proj.map { it.second }
                            val (c2d, cz) = project(Vec3(ox, oy, oz))
                            ProjectedBox(
                                comp = c,
                                center2D = c2d,
                                avgDepth = cz,
                                minX = pts.minOf { it.x },
                                maxX = pts.maxOf { it.x },
                                minY = pts.minOf { it.y },
                                maxY = pts.maxOf { it.y },
                                vertices2D = pts,
                                verticesZ = zs
                            )
                        }.sortedBy { it.avgDepth }

                        lastProjected = boxes

                        val projectedMap = boxes.associateBy { it.comp.id }

                        // Render back-to-front (case rendered as transparent wireframe shell)
                        boxes.forEach { box ->
                            val isSelected = box.comp.id == selectedId
                            val isRelated = selected.connectedTo.contains(box.comp.id)
                            val baseColor = Color(box.comp.colorHex)

                            if (box.comp.id == "case") {
                                val wireColor = if (isSelected) NeonPurple else Color(0xFF5D6A96)
                                val edges = listOf(
                                    0 to 1, 1 to 2, 2 to 3, 3 to 0,
                                    4 to 5, 5 to 6, 6 to 7, 7 to 4,
                                    0 to 4, 1 to 5, 2 to 6, 3 to 7
                                )
                                // Back panel subtle fill
                                val backPath = Path().apply {
                                    moveTo(box.vertices2D[0].x, box.vertices2D[0].y)
                                    lineTo(box.vertices2D[1].x, box.vertices2D[1].y)
                                    lineTo(box.vertices2D[2].x, box.vertices2D[2].y)
                                    lineTo(box.vertices2D[3].x, box.vertices2D[3].y)
                                    close()
                                }
                                drawPath(backPath, color = Color(0xFF15182B).copy(alpha = 0.52f))

                                // Glass side door (slides open horizontally when caseOpen = true!)
                                val slideOffset = Offset(glassOpenFactor * 100f, -glassOpenFactor * 18f)
                                val glassAlpha = (1f - glassOpenFactor * 0.72f).coerceIn(0.12f, 0.48f)
                                val glassPath = Path().apply {
                                    moveTo(box.vertices2D[4].x + slideOffset.x, box.vertices2D[4].y + slideOffset.y)
                                    lineTo(box.vertices2D[5].x + slideOffset.x, box.vertices2D[5].y + slideOffset.y)
                                    lineTo(box.vertices2D[6].x + slideOffset.x, box.vertices2D[6].y + slideOffset.y)
                                    lineTo(box.vertices2D[7].x + slideOffset.x, box.vertices2D[7].y + slideOffset.y)
                                    close()
                                }
                                drawPath(glassPath, color = ElectricBlue.copy(alpha = glassAlpha * 0.25f))
                                drawPath(glassPath, color = SubtleCyan.copy(alpha = glassAlpha), style = Stroke(width = 1.6f))

                                edges.forEach { (a, b) ->
                                    drawLine(wireColor.copy(alpha = 0.75f), box.vertices2D[a], box.vertices2D[b], strokeWidth = if (isSelected) 2.5f else 1.6f)
                                }
                            } else {
                                // Sort faces back-to-front
                                val orderedFaces = BoxFaces.mapIndexed { fIdx, f ->
                                    val zAvg = f.map { box.verticesZ[it] }.average().toFloat()
                                    Triple(fIdx, f, zAvg)
                                }.sortedBy { it.third }

                                orderedFaces.forEach { (fIdx, f, _) ->
                                    val path = Path().apply {
                                        moveTo(box.vertices2D[f[0]].x, box.vertices2D[f[0]].y)
                                        for (i in 1..3) lineTo(box.vertices2D[f[i]].x, box.vertices2D[f[i]].y)
                                        close()
                                    }
                                    val shade = FaceShade[fIdx]
                                    val r = (baseColor.red * shade).coerceIn(0f, 1f)
                                    val g = (baseColor.green * shade).coerceIn(0f, 1f)
                                    val b = (baseColor.blue * shade).coerceIn(0f, 1f)
                                    val faceAlpha = when {
                                        isSelected -> 0.96f
                                        isRelated -> 0.86f
                                        else -> 0.68f
                                    }
                                    drawPath(path, color = Color(r, g, b, faceAlpha))
                                    val strokeCol = when {
                                        isSelected -> SubtleCyan
                                        isRelated -> NeonPurple.copy(alpha = 0.85f)
                                        else -> Color.White.copy(alpha = 0.20f)
                                    }
                                    drawPath(path, color = strokeCol, style = Stroke(width = if (isSelected) 2.3f else 1f))
                                }

                                // Spinning fan emblem on CPU cooler
                                if (box.comp.id == "cooling") {
                                    val rad = (box.maxX - box.minX).coerceAtLeast(16f) * 0.24f
                                    drawCircle(
                                        color = SubtleCyan.copy(alpha = 0.35f),
                                        radius = rad,
                                        center = box.center2D,
                                        style = Stroke(width = 2f)
                                    )
                                    for (i in 0 until 4) {
                                        val ang = Math.toRadians((fanAngle + i * 90f).toDouble())
                                        val end = Offset(
                                            box.center2D.x + cos(ang).toFloat() * rad * 0.9f,
                                            box.center2D.y + sin(ang).toFloat() * rad * 0.9f
                                        )
                                        drawLine(
                                            color = SubtleCyan,
                                            start = box.center2D,
                                            end = end,
                                            strokeWidth = 2.6f,
                                            cap = StrokeCap.Round
                                        )
                                    }
                                }
                            }
                        }

                        // Highlight component relationship lines
                        if (showConnections) {
                            val selBox = projectedMap[selectedId]
                            if (selBox != null) {
                                selected.connectedTo.forEach { targetId ->
                                    val tBox = projectedMap[targetId]
                                    if (tBox != null) {
                                        drawLine(
                                            brush = Brush.linearGradient(listOf(SubtleCyan, NeonPurple)),
                                            start = selBox.center2D,
                                            end = tBox.center2D,
                                            strokeWidth = 2.5f,
                                            cap = StrokeCap.Round
                                        )
                                        drawCircle(SubtleCyan, radius = 5f, center = tBox.center2D)
                                    }
                                }
                                drawCircle(NeonPurple, radius = 6.5f, center = selBox.center2D)
                            }
                        }
                    }

                    // Overlay Hint Pills
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        TechPill("لمس و کشیدن: چرخش ۳D", SubtleCyan)
                        TechPill(if (caseOpen) "درب کیس: باز" else "درب کیس: بسته", if (caseOpen) NeonPurple else TextSecondary)
                    }
                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(12.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = DeepBlack.copy(alpha = 0.78f),
                        border = BorderStroke(1.dp, SubtleCyan.copy(alpha = 0.45f))
                    ) {
                        Text(
                            text = "انتخاب‌شده: ${selected.nameFa}",
                            style = MaterialTheme.typography.labelSmall,
                            color = SubtleCyan,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            // Quick Controls: Open Case + Show Links
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    NeonButton(
                        text = if (caseOpen) "بستن درِ کیس" else "باز کردن درِ کیس",
                        icon = Icons.Default.DoorSliding,
                        accent = if (caseOpen) ElectricBlue else NeonPurple,
                        onClick = { caseOpen = !caseOpen },
                        testTag = "toggle_case_door_btn",
                        modifier = Modifier.weight(1f)
                    )
                    NeonButton(
                        text = if (showConnections) "مخفی کردن ارتباط‌ها" else "نمایش ارتباط قطعات",
                        icon = Icons.Default.Link,
                        accent = if (showConnections) SubtleCyan else SurfaceStroke,
                        onClick = { showConnections = !showConnections },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Sliders: Exploded View + Zoom
            item {
                LabCard(accentColor = ElectricBlue, contentPadding = PaddingValues(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("نمای انفجاری (جداسازی قطعات)", style = MaterialTheme.typography.labelMedium, color = TextPrimary)
                        Text(PersianUtils.formatPercent((explodeTarget * 100).toInt()), style = MaterialTheme.typography.labelMedium, color = NeonPurple)
                    }
                    Slider(
                        value = explodeTarget,
                        onValueChange = { explodeTarget = it },
                        colors = SliderDefaults.colors(thumbColor = NeonPurple, activeTrackColor = NeonPurple)
                    )
                    Spacer(Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Default.ZoomIn, contentDescription = null, tint = SubtleCyan, modifier = Modifier.size(16.dp))
                            Text("بزرگ‌نمایی (Zoom)", style = MaterialTheme.typography.labelMedium, color = TextPrimary)
                        }
                        Text("${PersianUtils.toPersianDigits("%.1f".format(zoom))}×", style = MaterialTheme.typography.labelMedium, color = SubtleCyan)
                    }
                    Slider(
                        value = zoom,
                        onValueChange = { zoom = it },
                        valueRange = 0.65f..1.55f,
                        colors = SliderDefaults.colors(thumbColor = SubtleCyan, activeTrackColor = SubtleCyan)
                    )
                }
            }

            // Component Picker Chips
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(components, key = { it.id }) { comp ->
                        val active = comp.id == selectedId
                        Surface(
                            modifier = Modifier
                                .height(48.dp)
                                .clickable { selectedId = comp.id },
                            shape = RoundedCornerShape(12.dp),
                            color = if (active) Color(comp.colorHex).copy(alpha = 0.35f) else CharcoalCard,
                            border = BorderStroke(1.2.dp, if (active) SubtleCyan else SurfaceStroke)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp)) {
                                Text(
                                    comp.nameFa,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (active) TextPrimary else TextSecondary,
                                    fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }

            // Selected Component Details Card
            item {
                LabCard(highlighted = true, accentColor = NeonPurple) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(selected.nameFa, style = MaterialTheme.typography.titleLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
                            Text(PersianUtils.ltr(selected.nameEn), style = MaterialTheme.typography.labelMedium, color = SubtleCyan)
                        }
                        TechPill("مشخصات فنی", NeonPurple)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(selected.shortRole, style = MaterialTheme.typography.titleSmall, color = ElectricBlue)
                    Spacer(Modifier.height(8.dp))
                    Text(selected.detailedExplanation, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    Spacer(Modifier.height(8.dp))
                    TechPill(selected.specsSummary, SubtleCyan)
                    if (selected.connectedTo.isNotEmpty()) {
                        Spacer(Modifier.height(10.dp))
                        Text("ارتباط مستقیم با:", style = MaterialTheme.typography.labelSmall, color = TextPrimary)
                        Spacer(Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            selected.connectedTo.forEach { tid ->
                                val t = components.find { it.id == tid }
                                if (t != null) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = ElectricBlue.copy(alpha = 0.16f),
                                        modifier = Modifier.clickable { selectedId = tid }
                                    ) {
                                        Text(
                                            t.nameFa,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = ElectricBlue,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                    if (selected.relatedLessonId != null) {
                        Spacer(Modifier.height(12.dp))
                        NeonButton(
                            text = "مطالعه درس مرتبط در کتاب درسی",
                            accent = ElectricBlue,
                            onClick = { onOpenLesson(selected.relatedLessonId) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}
