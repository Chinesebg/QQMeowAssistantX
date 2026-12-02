package com.example.u7e5f3218e9.ui

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.core.graphics.drawable.toDrawable
import androidx.core.view.WindowCompat
import com.example.u7e5f3218e9.config.DesignLanguage
import com.example.u7e5f3218e9.config.ThemeMode
import com.example.u7e5f3218e9.config.ThemePalette
import top.yukonga.miuix.kmp.blur.isRuntimeShaderSupported
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeColorSpec
import top.yukonga.miuix.kmp.theme.ThemeController
import top.yukonga.miuix.kmp.theme.ThemePaletteStyle

/**
 * One theme host for the whole app. It builds the Miuix palette from the selected seed and
 * derives a Material3 ColorScheme from the same HCT values, so the two design languages
 * share one preset palette and both switch without recreating the Activity.
 */
@Composable
fun MiaoAssistantTheme(
    themeMode: ThemeMode,
    palette: ThemePalette,
    useMonet: Boolean,
    designLanguage: DesignLanguage,
    liquidGlassEnabled: Boolean,
    glassParams: LiquidGlassParams,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val systemDark = isSystemInDarkTheme()
    val darkTheme = themeMode == ThemeMode.DARK || (themeMode == ThemeMode.SYSTEM && systemDark)

    val controller = remember(themeMode, palette, useMonet, darkTheme) {
        val mode = if (darkTheme) ColorSchemeMode.MonetDark else ColorSchemeMode.MonetLight
        ThemeController(
            colorSchemeMode = mode,
            keyColor = if (useMonet) null else palette.seed,
            colorSpec = ThemeColorSpec.Spec2025,
            paletteStyle = if (useMonet) ThemePaletteStyle.TonalSpot else palette.paletteStyle,
            isDark = darkTheme,
        )
    }

    MiuixTheme(controller = controller) {
        val surfaceColor = MiuixTheme.colorScheme.surface
        val backgroundColor = MiuixTheme.colorScheme.background
        SideEffect {
            val activity = context.findActivity() ?: return@SideEffect
            val window = activity.window
            window.setBackgroundDrawable(surfaceColor.toArgb().toDrawable())
            @Suppress("DEPRECATION")
            window.statusBarColor = Color.Transparent.toArgb()
            @Suppress("DEPRECATION")
            window.navigationBarColor = Color.Transparent.toArgb()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                window.isNavigationBarContrastEnforced = false
            }
            WindowCompat.getInsetsController(window, window.decorView).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
            activity.window.decorView.setBackgroundColor(backgroundColor.toArgb())
        }

        ProvideMiaoDesign(
            design = designLanguage,
            palette = palette,
            liquidGlass = liquidGlassEnabled && isRuntimeShaderSupported(),
            glassParams = glassParams,
            content = content,
        )
    }
}

internal fun Context.findActivity(): Activity? {
    var current: Context = this
    while (current is ContextWrapper) {
        if (current is Activity) return current
        current = current.baseContext
    }
    return null
}
