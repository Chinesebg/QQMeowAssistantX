package com.example.u7e5f3218e9.ui

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.u7e5f3218e9.ui.liquid.lens
import com.example.u7e5f3218e9.ui.liquid.vibrancy
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.blur.LayerBackdrop
import top.yukonga.miuix.kmp.blur.blur
import top.yukonga.miuix.kmp.blur.drawBackdrop
import top.yukonga.miuix.kmp.blur.highlight.Highlight

/** Backdrop captured behind the current page, sampled by cards and bars. */
internal val LocalGlassBackdrop = staticCompositionLocalOf<LayerBackdrop?> { null }

/**
 * Adjustable block-level liquid-glass parameters. The defaults give a readable card; the
 * appearance screen exposes them so refraction can actually be tuned on-device.
 */
data class LiquidGlassParams(
    val cornerRadius: Dp = 24.dp,
    val blurRadius: Dp = 18.dp,
    val refractionHeight: Dp = 14.dp,
    val refractionAmount: Dp = 22.dp,
    val chromaticAberration: Float = 0f,
    val tintAlpha: Float = 0.34f,
)

internal val LocalLiquidGlassParams = staticCompositionLocalOf { LiquidGlassParams() }

object MiaoGlass {
    val supported: Boolean
        @Composable @ReadOnlyComposable get() = top.yukonga.miuix.kmp.blur.isRuntimeShaderSupported()

    val active: Boolean
        @Composable @ReadOnlyComposable get() = MiaoTheme.liquidGlass && supported

    val params: LiquidGlassParams
        @Composable @ReadOnlyComposable get() = LocalLiquidGlassParams.current
}

/**
 * Real refractive glass: the backdrop is sampled through the rounded shape with vibrancy,
 * Gaussian blur and a lens/dispersion shader. [tint] is the only surface colour, so the
 * effect is not hidden behind an opaque card background.
 */
@Composable
fun Modifier.miaoGlass(
    shape: Shape = RoundedCornerShape(MiaoGlass.params.cornerRadius),
    tint: Color = MiaoTheme.colors.surfaceContainer,
    backdrop: Backdrop? = LocalGlassBackdrop.current,
): Modifier {
    if (!MiaoGlass.active || backdrop == null) return this
    val p = MiaoGlass.params
    val density = LocalDensity.current
    val edgeHighlight = if (MiaoTheme.colors.isDark) {
        Highlight.GlassStrokeMiddleDark
    } else {
        Highlight.GlassStrokeMiddleLight
    }
    return this
        .drawBackdrop(
            backdrop = backdrop,
            shape = { shape },
            effects = {
                vibrancy()
                blur(with(density) { p.blurRadius.toPx() })
                lens(
                    refractionHeight = with(density) { p.refractionHeight.toPx() },
                    refractionAmount = with(density) { p.refractionAmount.toPx() },
                    depthEffect = true,
                    chromaticAberration = p.chromaticAberration,
                )
            },
            highlight = { edgeHighlight },
            onDrawSurface = {
                drawRect(tint.copy(alpha = p.tintAlpha))
            },
        )
        .clip(shape)
}

@Composable
fun Modifier.miaoGlassBar(
    tint: Color,
    backdrop: Backdrop?,
    shape: Shape = RectangleShape,
    blurRadius: Dp = MiaoGlass.params.blurRadius,
): Modifier {
    if (!MiaoGlass.active || backdrop == null) return this
    val p = MiaoGlass.params
    val density = LocalDensity.current
    val edgeHighlight = if (MiaoTheme.colors.isDark) {
        Highlight.GlassStrokeMiddleDark
    } else {
        Highlight.GlassStrokeMiddleLight
    }
    return this
        .drawBackdrop(
            backdrop = backdrop,
            shape = { shape },
            effects = {
                vibrancy()
                blur(with(density) { blurRadius.toPx() })
                lens(
                    refractionHeight = with(density) { p.refractionHeight.toPx() },
                    refractionAmount = with(density) { p.refractionAmount.toPx() },
                    depthEffect = false,
                    chromaticAberration = p.chromaticAberration,
                )
            },
            highlight = { edgeHighlight },
            onDrawSurface = {
                drawRect(tint.copy(alpha = p.tintAlpha))
            },
        )
        .clip(shape)
}
