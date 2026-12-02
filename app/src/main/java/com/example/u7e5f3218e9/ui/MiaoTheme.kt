package com.example.u7e5f3218e9.ui

import androidx.compose.foundation.LocalIndication
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp
import com.example.u7e5f3218e9.config.DesignLanguage
import com.example.u7e5f3218e9.config.ThemePalette
import top.yukonga.miuix.kmp.theme.Colors as MiuixColors
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * Semantic colours shared by both design languages. Every page reads from here instead of
 * reading Miuix or Material3 locals directly, so switching the design language cannot leave
 * a component with the wrong palette.
 */
data class MiaoColors(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tertiaryContainer: Color,
    val onTertiaryContainer: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val surfaceContainerHighest: Color,
    val outline: Color,
    val dividerLine: Color,
    val error: Color,
    val onError: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
) {
    val isDark: Boolean get() = background.luminance() < 0.5f
}

internal val LocalMiaoColors = staticCompositionLocalOf {
    // A safe light fallback for tooling/previews; the theme host always provides real values.
    MiaoColors(
        primary = Color(0xFF356DA6), onPrimary = Color.White,
        primaryContainer = Color(0xFFD6E6FA), onPrimaryContainer = Color(0xFF0F2A45),
        secondary = Color(0xFF52657C), onSecondary = Color.White,
        secondaryContainer = Color(0xFFD9E5F2), onSecondaryContainer = Color(0xFF172A3A),
        tertiaryContainer = Color(0xFFF3E4C8), onTertiaryContainer = Color(0xFF3A2F12),
        background = Color(0xFFF6F8FC), onBackground = Color(0xFF1A1C20),
        surface = Color(0xFFF9FAFD), onSurface = Color(0xFF1A1C20),
        surfaceVariant = Color(0xFFDFE6EF), onSurfaceVariant = Color(0xFF43474E),
        surfaceContainer = Color(0xFFEDF1F7), surfaceContainerHigh = Color(0xFFE6EBF2),
        surfaceContainerHighest = Color(0xFFDFE5ED),
        outline = Color(0xFF73777F), dividerLine = Color(0xFFC7D0DB),
        error = Color(0xFFBA1A1A), onError = Color.White,
        errorContainer = Color(0xFFFFDAD6), onErrorContainer = Color(0xFF410002),
    )
}
internal val LocalDesignLanguage = staticCompositionLocalOf { DesignLanguage.MIUIX }
internal val LocalThemePalette = staticCompositionLocalOf { ThemePalette.PEACH }
internal val LocalLiquidGlassEnabled = staticCompositionLocalOf { true }

object MiaoTheme {
    val colors: MiaoColors
        @Composable @ReadOnlyComposable get() = LocalMiaoColors.current

    val design: DesignLanguage
        @Composable @ReadOnlyComposable get() = LocalDesignLanguage.current

    val isMaterial3: Boolean
        @Composable @ReadOnlyComposable get() = LocalDesignLanguage.current == DesignLanguage.MATERIAL3

    val palette: ThemePalette
        @Composable @ReadOnlyComposable get() = LocalThemePalette.current

    val liquidGlass: Boolean
        @Composable @ReadOnlyComposable get() = LocalLiquidGlassEnabled.current
}

private fun MiuixColors.toMiaoColors() = MiaoColors(
    primary = primary,
    onPrimary = onPrimary,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,
    secondary = secondary,
    onSecondary = onSecondary,
    secondaryContainer = secondaryContainer,
    onSecondaryContainer = onSecondaryContainer,
    tertiaryContainer = tertiaryContainer,
    onTertiaryContainer = onTertiaryContainer,
    background = background,
    onBackground = onBackground,
    surface = surface,
    onSurface = onSurface,
    surfaceVariant = surfaceVariant,
    onSurfaceVariant = onSurfaceVariantSummary,
    surfaceContainer = surfaceContainer,
    surfaceContainerHigh = surfaceContainerHigh,
    surfaceContainerHighest = surfaceContainerHighest,
    outline = outline,
    dividerLine = dividerLine,
    error = error,
    onError = onError,
    errorContainer = errorContainer,
    onErrorContainer = onErrorContainer,
)

private fun ColorScheme.toMiaoColors() = MiaoColors(
    primary = primary,
    onPrimary = onPrimary,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,
    secondary = secondary,
    onSecondary = onSecondary,
    secondaryContainer = secondaryContainer,
    onSecondaryContainer = onSecondaryContainer,
    tertiaryContainer = tertiaryContainer,
    onTertiaryContainer = onTertiaryContainer,
    background = background,
    onBackground = onBackground,
    surface = surface,
    onSurface = onSurface,
    surfaceVariant = surfaceVariant,
    onSurfaceVariant = onSurfaceVariant,
    surfaceContainer = surfaceContainer,
    surfaceContainerHigh = surfaceContainerHigh,
    surfaceContainerHighest = surfaceContainerHighest,
    outline = outline,
    dividerLine = outlineVariant,
    error = error,
    onError = onError,
    errorContainer = errorContainer,
    onErrorContainer = onErrorContainer,
)

/** Makes a Material3 scheme from the exact same HCT palette used by Miuix. */
private fun m3Scheme(source: MiuixColors, dark: Boolean): ColorScheme {
    val mapped = source.toMiaoColors()
    return if (!dark) {
        lightColorScheme(
            primary = mapped.primary,
            onPrimary = mapped.onPrimary,
            primaryContainer = mapped.primaryContainer,
            onPrimaryContainer = mapped.onPrimaryContainer,
            secondary = mapped.secondary,
            onSecondary = mapped.onSecondary,
            secondaryContainer = mapped.secondaryContainer,
            onSecondaryContainer = mapped.onSecondaryContainer,
            tertiary = mapped.secondary,
            onTertiary = mapped.onSecondary,
            tertiaryContainer = mapped.tertiaryContainer,
            onTertiaryContainer = mapped.onTertiaryContainer,
            background = mapped.background,
            onBackground = mapped.onBackground,
            surface = mapped.surface,
            onSurface = mapped.onSurface,
            surfaceVariant = mapped.surfaceVariant,
            onSurfaceVariant = mapped.onSurfaceVariant,
            surfaceContainer = mapped.surfaceContainer,
            surfaceContainerHigh = mapped.surfaceContainerHigh,
            surfaceContainerHighest = mapped.surfaceContainerHighest,
            outline = mapped.outline,
            outlineVariant = mapped.dividerLine,
            error = mapped.error,
            onError = mapped.onError,
            errorContainer = mapped.errorContainer,
            onErrorContainer = mapped.onErrorContainer,
            surfaceTint = mapped.primary,
        )
    } else {
        darkColorScheme(
            primary = mapped.primary,
            onPrimary = mapped.onPrimary,
            primaryContainer = mapped.primaryContainer,
            onPrimaryContainer = mapped.onPrimaryContainer,
            secondary = mapped.secondary,
            onSecondary = mapped.onSecondary,
            secondaryContainer = mapped.secondaryContainer,
            onSecondaryContainer = mapped.onSecondaryContainer,
            tertiary = mapped.secondary,
            onTertiary = mapped.onSecondary,
            tertiaryContainer = mapped.tertiaryContainer,
            onTertiaryContainer = mapped.onTertiaryContainer,
            background = mapped.background,
            onBackground = mapped.onBackground,
            surface = mapped.surface,
            onSurface = mapped.onSurface,
            surfaceVariant = mapped.surfaceVariant,
            onSurfaceVariant = mapped.onSurfaceVariant,
            surfaceContainer = mapped.surfaceContainer,
            surfaceContainerHigh = mapped.surfaceContainerHigh,
            surfaceContainerHighest = mapped.surfaceContainerHighest,
            outline = mapped.outline,
            outlineVariant = mapped.dividerLine,
            error = mapped.error,
            onError = mapped.onError,
            errorContainer = mapped.errorContainer,
            onErrorContainer = mapped.onErrorContainer,
            surfaceTint = mapped.primary,
        )
    }
}

private val MiaoMaterialShapes = Shapes(
    extraSmall = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
    small = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
    medium = androidx.compose.foundation.shape.RoundedCornerShape(18.dp),
    large = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
    extraLarge = androidx.compose.foundation.shape.RoundedCornerShape(30.dp),
)

@Composable
internal fun ProvideMiaoDesign(
    design: DesignLanguage,
    palette: ThemePalette,
    liquidGlass: Boolean,
    glassParams: LiquidGlassParams,
    content: @Composable () -> Unit,
) {
    val miuixIndication = LocalIndication.current
    val m3 = m3Scheme(MiuixTheme.colorScheme, MiuixTheme.colorScheme.background.luminance() < 0.5f)
    MaterialTheme(
        colorScheme = m3,
        typography = Typography(),
        shapes = MiaoMaterialShapes,
    ) {
        val colors = if (design == DesignLanguage.MATERIAL3) {
            MaterialTheme.colorScheme.toMiaoColors()
        } else {
            MiuixTheme.colorScheme.toMiaoColors()
        }
        CompositionLocalProvider(
            LocalMiaoColors provides colors,
            LocalDesignLanguage provides design,
            LocalThemePalette provides palette,
            LocalLiquidGlassEnabled provides liquidGlass,
            LocalLiquidGlassParams provides glassParams,
            LocalIndication provides if (design == DesignLanguage.MIUIX) {
                miuixIndication
            } else {
                LocalIndication.current
            },
        ) {
            content()
        }
    }
}
