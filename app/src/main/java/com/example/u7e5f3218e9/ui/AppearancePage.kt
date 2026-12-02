package com.example.u7e5f3218e9.ui

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BlurOn
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ColorLens
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.SpaceBar
import androidx.compose.material.icons.rounded.Wallpaper
import androidx.compose.material.icons.rounded.Undo
import androidx.compose.material.icons.rounded.Waves
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.u7e5f3218e9.R
import com.example.u7e5f3218e9.config.AppConfig
import com.example.u7e5f3218e9.config.DesignLanguage
import com.example.u7e5f3218e9.config.ThemeMode
import com.example.u7e5f3218e9.config.ThemePalette
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeColorSpec
import top.yukonga.miuix.kmp.theme.ThemeController

@Composable
internal fun AppearancePage(
    config: AppConfig,
    onConfigChange: (AppConfig) -> Unit,
    onBack: () -> Unit,
    onOpenGlass: () -> Unit,
) {
    val context = LocalContext.current
    val glassSupported = MiaoGlass.supported
    val backgroundLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION,
                )
            } catch (_: Exception) {
            }
            onConfigChange(config.copy(backgroundUri = uri.toString()))
        }
    }

    val dark = MiaoTheme.colors.isDark
    val modeNames = listOf(
        stringResource(R.string.theme_system),
        stringResource(R.string.theme_light),
        stringResource(R.string.theme_dark),
    )

    MiaoPage(
        title = R.string.settings_appearance,
        bottomInnerPadding = 0.dp,
        transparentBackground = config.backgroundUri.isNotEmpty(),
        navigationIcon = { MiaoBackButton(onBack) },
    ) {
        item {
            ThemeHeroCard(config)
            Spacer(Modifier.height(14.dp))

            MiaoSectionHeader(stringResource(R.string.theme_section_palette))
            MiaoCard(
                modifier = Modifier.fillMaxWidth(),
                insideMargin = PaddingValues(horizontal = 10.dp, vertical = 12.dp),
            ) {
                PaletteGrid(
                    selected = config.palette,
                    dark = dark,
                    useMonet = config.useMonet,
                    onSelected = { palette ->
                        onConfigChange(config.copy(themeColor = palette.storedValue, useMonet = false))
                    },
                )
            }

            Spacer(Modifier.height(14.dp))
            MiaoSectionHeader(stringResource(R.string.theme_section_design))
            DesignLanguagePicker(
                selected = config.designLanguage,
                onSelected = { onConfigChange(config.copy(designLanguage = it)) },
            )

            Spacer(Modifier.height(14.dp))
            MiaoSectionHeader(stringResource(R.string.theme_section_mode))
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoDropdownRow(
                    items = modeNames,
                    selectedIndex = ThemeMode.entries.indexOf(config.themeMode),
                    title = stringResource(R.string.theme_mode),
                    summary = stringResource(R.string.theme_mode_summary_live),
                    startAction = { PreferenceIcon(Icons.Rounded.ColorLens) },
                    onSelectedIndexChange = { index ->
                        onConfigChange(config.copy(themeMode = ThemeMode.entries[index]))
                    },
                )
                MiaoSwitchRow(
                    checked = config.useMonet,
                    onCheckedChange = { onConfigChange(config.copy(useMonet = it)) },
                    title = stringResource(R.string.theme_follow_wallpaper),
                    summary = stringResource(R.string.theme_follow_wallpaper_summary),
                    startAction = { PreferenceIcon(Icons.Rounded.Wallpaper) },
                )
            }

            Spacer(Modifier.height(14.dp))
            MiaoSectionHeader(stringResource(R.string.theme_section_interface))
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoSwitchRow(
                    checked = config.liquidGlassEnabled && glassSupported,
                    onCheckedChange = { onConfigChange(config.copy(liquidGlassEnabled = it)) },
                    title = stringResource(R.string.liquid_glass_title),
                    summary = stringResource(
                        if (glassSupported) R.string.liquid_glass_global_summary else R.string.blur_unsupported_summary,
                    ),
                    startAction = { PreferenceIcon(Icons.Rounded.BlurOn) },
                    enabled = glassSupported,
                )
                if (glassSupported && config.liquidGlassEnabled) {
                    MiaoArrowRow(
                        title = stringResource(R.string.glass_effect_open),
                        summary = stringResource(R.string.glass_effect_open_summary),
                        startAction = { PreferenceIcon(Icons.Rounded.BlurOn) },
                        onClick = onOpenGlass,
                    )
                }
                MiaoSwitchRow(
                    checked = config.fixedBottomBar,
                    onCheckedChange = { onConfigChange(config.copy(fixedBottomBar = it)) },
                    title = stringResource(R.string.settings_fixed_bottom_bar),
                    summary = stringResource(R.string.settings_fixed_bottom_bar_desc),
                    startAction = { PreferenceIcon(Icons.Rounded.SpaceBar) },
                )
                MiaoSwitchRow(
                    checked = config.predictiveBackEnabled,
                    onCheckedChange = { onConfigChange(config.copy(predictiveBackEnabled = it)) },
                    title = stringResource(R.string.predictive_back_title),
                    summary = stringResource(R.string.predictive_back_summary),
                    startAction = { PreferenceIcon(Icons.Rounded.Undo) },
                )
            }

            Spacer(Modifier.height(14.dp))
            MiaoSectionHeader(stringResource(R.string.theme_section_background))
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoArrowRow(
                    title = stringResource(R.string.settings_bg_image),
                    startAction = { PreferenceIcon(Icons.Rounded.Wallpaper) },
                    onClick = { backgroundLauncher.launch(arrayOf("image/*")) },
                )
                MiaoArrowRow(
                    title = stringResource(R.string.settings_bg_clear),
                    startAction = { PreferenceIcon(Icons.Rounded.Wallpaper) },
                    onClick = { onConfigChange(config.copy(backgroundUri = "")) },
                )
                MiaoSliderRow(
                    value = config.backgroundBrightness.toFloat(),
                    onValueChange = { onConfigChange(config.copy(backgroundBrightness = it.toInt())) },
                    title = stringResource(R.string.settings_bg_dim),
                    valueText = config.backgroundBrightness.toString(),
                    valueRange = -100f..100f,
                )
                MiaoSliderRow(
                    value = config.backgroundBlur.toFloat(),
                    onValueChange = { onConfigChange(config.copy(backgroundBlur = it.toInt())) },
                    title = stringResource(R.string.settings_bg_blur),
                    valueText = config.backgroundBlur.toString(),
                    valueRange = 0f..50f,
                )
            }
        }
    }
}

@Composable
private fun DesignLanguagePicker(
    selected: DesignLanguage,
    onSelected: (DesignLanguage) -> Unit,
) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        DesignLanguageCard(
            design = DesignLanguage.MIUIX,
            selected = selected == DesignLanguage.MIUIX,
            onClick = { onSelected(DesignLanguage.MIUIX) },
            modifier = Modifier.weight(1f),
        )
        DesignLanguageCard(
            design = DesignLanguage.MATERIAL3,
            selected = selected == DesignLanguage.MATERIAL3,
            onClick = { onSelected(DesignLanguage.MATERIAL3) },
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun DesignLanguageCard(
    design: DesignLanguage,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MiaoTheme.colors
    val shape = RoundedCornerShape(22.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(if (selected) colors.primaryContainer else colors.surfaceContainerHigh.copy(alpha = 0.62f))
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                color = if (selected) colors.primary else colors.dividerLine.copy(alpha = 0.35f),
                shape = shape,
            )
            .clickable(onClick = onClick)
            .padding(14.dp),
    ) {
        MiaoIcon(
            imageVector = if (design == DesignLanguage.MIUIX) Icons.Rounded.SpaceBar else Icons.Rounded.Dashboard,
            contentDescription = null,
            tint = if (selected) colors.onPrimaryContainer else colors.primary,
            modifier = Modifier.size(24.dp),
        )
        Spacer(Modifier.height(8.dp))
        MiaoText(
            text = stringResource(
                if (design == DesignLanguage.MIUIX) R.string.design_language_miuix else R.string.design_language_material3,
            ),
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (selected) colors.onPrimaryContainer else colors.onSurface,
        )
        Spacer(Modifier.height(3.dp))
        MiaoText(
            text = stringResource(
                if (design == DesignLanguage.MIUIX) {
                    R.string.design_language_miuix_summary
                } else {
                    R.string.design_language_material3_summary
                },
            ),
            fontSize = 11.sp,
            lineHeight = 15.sp,
            color = if (selected) colors.onPrimaryContainer.copy(alpha = 0.72f) else colors.onSurfaceVariant,
        )
    }
}

@Composable
private fun ThemeHeroCard(config: AppConfig) {
    val palette = config.palette
    val container = MiaoTheme.colors.primaryContainer
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(176.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(container),
    ) {
        Image(
            painter = painterResource(R.drawable.miao_hero),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(176.dp),
            contentScale = ContentScale.Crop,
            alignment = Alignment.BottomEnd,
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(176.dp)
                .background(
                    Brush.verticalGradient(
                        0f to Color.Transparent,
                        0.42f to container.copy(alpha = 0.12f),
                        1f to container.copy(alpha = 0.94f),
                    ),
                ),
        )
        MiaoText(
            text = stringResource(R.string.theme_hero_title),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(18.dp),
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = MiaoTheme.colors.onPrimaryContainer.copy(alpha = 0.86f),
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = 18.dp, vertical = 14.dp),
        ) {
            MiaoText(
                text = stringResource(palette.labelRes),
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = MiaoTheme.colors.onPrimaryContainer,
            )
            Spacer(Modifier.height(2.dp))
        }
    }
}

@Composable
private fun PaletteGrid(
    selected: ThemePalette,
    dark: Boolean,
    useMonet: Boolean,
    onSelected: (ThemePalette) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        ThemePalette.entries.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { palette ->
                    PaletteCard(
                        palette = palette,
                        selected = !useMonet && palette == selected,
                        dark = dark,
                        onClick = { onSelected(palette) },
                        modifier = Modifier.weight(1f),
                    )
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun PaletteCard(
    palette: ThemePalette,
    selected: Boolean,
    dark: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val outer = MiaoTheme.colors
    val controller = remember(palette, dark) {
        ThemeController(
            colorSchemeMode = if (dark) ColorSchemeMode.MonetDark else ColorSchemeMode.MonetLight,
            keyColor = palette.seed,
            colorSpec = ThemeColorSpec.Spec2025,
            paletteStyle = palette.paletteStyle,
            isDark = dark,
        )
    }
    val shape = RoundedCornerShape(20.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(outer.surfaceContainerHigh.copy(alpha = 0.62f))
            .then(
                if (selected) Modifier.border(1.5.dp, outer.primary, shape)
                else Modifier.border(1.dp, outer.dividerLine.copy(alpha = 0.35f), shape),
            )
            .clickable(onClick = onClick)
            .padding(10.dp),
    ) {
        MiuixTheme(controller = controller) {
            val preview = MiuixTheme.colorScheme
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(preview.surface),
            ) {
                Box(
                    modifier = Modifier
                        .width(30.dp)
                        .height(42.dp)
                        .background(preview.primary),
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(42.dp)
                        .background(preview.primaryContainer),
                )
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height(42.dp)
                        .background(preview.secondaryContainer),
                )
                Box(
                    modifier = Modifier
                        .padding(6.dp)
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(palette.accent, CircleShape),
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                MiaoText(
                    text = stringResource(palette.labelRes),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
            if (selected) {
                MiaoIcon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = stringResource(R.string.theme_selected),
                    tint = outer.primary,
                    modifier = Modifier.size(18.dp),
                )
            } else if (palette == ThemePalette.WHALE) {
                MiaoIcon(
                    imageVector = Icons.Rounded.Waves,
                    contentDescription = null,
                    tint = palette.accent.copy(alpha = 0.72f),
                    modifier = Modifier.size(18.dp),
                )
            } else {
                MiaoIcon(
                    imageVector = Icons.Rounded.Palette,
                    contentDescription = null,
                    tint = outer.onSurfaceVariant.copy(alpha = 0.55f),
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}
