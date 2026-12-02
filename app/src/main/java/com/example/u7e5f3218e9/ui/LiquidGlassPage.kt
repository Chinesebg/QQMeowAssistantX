package com.example.u7e5f3218e9.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.u7e5f3218e9.R
import com.example.u7e5f3218e9.config.AppConfig
import top.yukonga.miuix.kmp.blur.layerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop

/**
 * Dedicated liquid-glass playground: a live refractive preview on top and the actual
 * block-glass tuning sliders below.
 */
@Composable
internal fun LiquidGlassPage(
    config: AppConfig,
    onConfigChange: (AppConfig) -> Unit,
    onBack: () -> Unit,
) {
    MiaoPage(
        title = R.string.liquid_glass_title,
        bottomInnerPadding = 0.dp,
        transparentBackground = config.backgroundUri.isNotEmpty(),
        navigationIcon = { MiaoBackButton(onBack) },
    ) {
        item {
            MiaoSectionHeader(stringResource(R.string.glass_effect_preview))
            LiquidGlassPreview()
            Spacer(Modifier.height(14.dp))
            MiaoSectionHeader(stringResource(R.string.glass_effect_tuning))
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoSliderRow(
                    value = config.glassCornerRadius.toFloat(),
                    onValueChange = { onConfigChange(config.copy(glassCornerRadius = it.toInt())) },
                    title = stringResource(R.string.glass_corner_radius),
                    valueText = config.glassCornerRadius.toString(),
                    valueRange = 0f..48f,
                )
                MiaoSliderRow(
                    value = config.glassBlurRadius.toFloat(),
                    onValueChange = { onConfigChange(config.copy(glassBlurRadius = it.toInt())) },
                    title = stringResource(R.string.glass_blur_radius),
                    valueText = config.glassBlurRadius.toString(),
                    valueRange = 0f..40f,
                )
                MiaoSliderRow(
                    value = config.glassRefractionHeight.toFloat(),
                    onValueChange = { onConfigChange(config.copy(glassRefractionHeight = it.toInt())) },
                    title = stringResource(R.string.glass_refraction_height),
                    valueText = config.glassRefractionHeight.toString(),
                    valueRange = 0f..40f,
                )
                MiaoSliderRow(
                    value = config.glassRefractionAmount.toFloat(),
                    onValueChange = { onConfigChange(config.copy(glassRefractionAmount = it.toInt())) },
                    title = stringResource(R.string.glass_refraction_amount),
                    valueText = config.glassRefractionAmount.toString(),
                    valueRange = 0f..48f,
                )
                MiaoSliderRow(
                    value = config.glassChromaticAberration.toFloat(),
                    onValueChange = { onConfigChange(config.copy(glassChromaticAberration = it.toInt())) },
                    title = stringResource(R.string.glass_chromatic_aberration),
                    valueText = config.glassChromaticAberration.toString(),
                    valueRange = 0f..100f,
                )
            }
        }
    }
}

@Composable
private fun LiquidGlassPreview() {
    val colors = MiaoTheme.colors
    val palette = MiaoTheme.palette
    val backdrop = rememberLayerBackdrop()
    val corner = MiaoGlass.params.cornerRadius

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .clip(RoundedCornerShape(28.dp)),
    ) {
        // This layer is the background the glass block refracts.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .layerBackdrop(backdrop),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            listOf(
                                colors.primaryContainer,
                                colors.background,
                                colors.secondaryContainer,
                            ),
                        ),
                    ),
            )
            Canvas(modifier = Modifier.fillMaxSize()) {
                val r = size.minDimension
                drawCircle(
                    color = palette.accent.copy(alpha = 0.55f),
                    radius = r * 0.34f,
                    center = Offset(size.width * 0.82f, size.height * 0.24f),
                )
                drawCircle(
                    color = colors.primary.copy(alpha = 0.42f),
                    radius = r * 0.24f,
                    center = Offset(size.width * 0.18f, size.height * 0.72f),
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.55f),
                    radius = r * 0.08f,
                    center = Offset(size.width * 0.34f, size.height * 0.24f),
                )
                drawCircle(
                    color = colors.onBackground.copy(alpha = 0.18f),
                    radius = r * 0.05f,
                    center = Offset(size.width * 0.68f, size.height * 0.78f),
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .width(250.dp)
                .height(142.dp)
                .miaoGlass(
                    shape = RoundedCornerShape(corner),
                    tint = colors.surfaceContainer,
                    backdrop = backdrop,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                MiaoText(
                    text = stringResource(R.string.glass_effect_preview_label),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(Modifier.height(4.dp))
                MiaoText(
                    text = "MIAO GLASS",
                    fontSize = 11.sp,
                    color = MiaoTheme.colors.onSurfaceVariant,
                )
            }
        }
    }
}
