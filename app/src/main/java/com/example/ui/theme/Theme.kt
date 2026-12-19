package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

val LocalGlowEnabled = compositionLocalOf { true }

private val ColorBorderMuted = androidx.compose.ui.graphics.Color(0xFF222644)

private val HardwareLabColorScheme = darkColorScheme(
    primary = NeonPurple,
    onPrimary = DeepBlack,
    primaryContainer = NeonPurpleDim,
    onPrimaryContainer = NeonPurpleBright,
    secondary = ElectricBlue,
    onSecondary = DeepBlack,
    secondaryContainer = ElectricBlueDim,
    onSecondaryContainer = ElectricBlueBright,
    tertiary = SubtleCyan,
    onTertiary = DeepBlack,
    tertiaryContainer = SubtleCyanDim,
    onTertiaryContainer = SubtleCyan,
    background = DeepBlack,
    onBackground = TextPrimary,
    surface = ObsidianSurface,
    onSurface = TextPrimary,
    surfaceVariant = CharcoalCard,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = DeepBlack,
    surfaceContainerLow = ObsidianSurface,
    surfaceContainer = CharcoalCard,
    surfaceContainerHigh = CharcoalElevated,
    surfaceContainerHighest = CharcoalElevated,
    outline = SurfaceStroke,
    outlineVariant = ColorBorderMuted,
    error = RoseError,
    onError = TextPrimary
)

private val HardwareLabShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun HardwareLabTheme(
    fontScale: Float = 1f,
    glowEnabled: Boolean = true,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl,
        LocalGlowEnabled provides glowEnabled
    ) {
        MaterialTheme(
            colorScheme = HardwareLabColorScheme,
            typography = buildHardwareLabTypography(fontScale),
            shapes = HardwareLabShapes,
            content = content
        )
    }
}
