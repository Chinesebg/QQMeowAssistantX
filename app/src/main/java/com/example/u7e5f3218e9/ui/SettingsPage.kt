package com.example.u7e5f3218e9.ui

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.TagFaces
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.u7e5f3218e9.AiConfig
import com.example.u7e5f3218e9.BuildConfig
import com.example.u7e5f3218e9.R
import com.example.u7e5f3218e9.config.AppConfig
import com.example.u7e5f3218e9.config.DesignLanguage
import com.example.u7e5f3218e9.config.ThemeMode

@Composable
internal fun SettingsPage(
    config: AppConfig,
    bottomInnerPadding: Dp,
    onOpenAppearance: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenPrivacy: () -> Unit,
    onOpenEasterEgg: () -> Unit,
    onConfigChange: (AppConfig) -> Unit,
    onScrollDown: (Boolean) -> Unit = {},
) {
    val context = LocalContext.current
    var showAiDialog by remember { mutableStateOf(false) }
    var showDisclaimer by remember { mutableStateOf(false) }
    var languageTapCount by remember { mutableIntStateOf(0) }
    var lastLanguageTap by remember { mutableLongStateOf(0L) }

    val modeLabel = stringResource(
        when (config.themeMode) {
            ThemeMode.SYSTEM -> R.string.theme_system
            ThemeMode.LIGHT -> R.string.theme_light
            ThemeMode.DARK -> R.string.theme_dark
        },
    )
    val paletteLabel = stringResource(config.palette.labelRes)
    val designLabel = stringResource(
        if (config.designLanguage == DesignLanguage.MIUIX) {
            R.string.design_language_miuix
        } else {
            R.string.design_language_material3
        },
    )
    val themeSummary = stringResource(R.string.theme_design_summary, paletteLabel, designLabel, modeLabel)

    MiaoPage(
        title = R.string.nav_settings,
        bottomInnerPadding = bottomInnerPadding,
        transparentBackground = config.backgroundUri.isNotEmpty(),
        onScrollDown = onScrollDown,
    ) {
        item {
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoArrowRow(
                    title = stringResource(R.string.settings_appearance),
                    summary = themeSummary,
                    startAction = { PreferenceIcon(Icons.Rounded.Palette) },
                    onClick = onOpenAppearance,
                )
            }

            Spacer(Modifier.height(14.dp))
            MiaoSectionHeader(stringResource(R.string.settings_section_notification))
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoSwitchRow(
                    checked = config.aiToastEnabled,
                    onCheckedChange = { onConfigChange(config.copy(aiToastEnabled = it)) },
                    title = stringResource(R.string.settings_ai_toast),
                    summary = stringResource(R.string.settings_ai_toast_desc),
                    startAction = { PreferenceIcon(Icons.Rounded.Info) },
                )
                MiaoArrowRow(
                    title = stringResource(R.string.settings_ai),
                    summary = stringResource(R.string.settings_ai_summary),
                    startAction = { PreferenceIcon(Icons.Rounded.Settings) },
                    onClick = { showAiDialog = true },
                )
            }

            Spacer(Modifier.height(14.dp))
            MiaoSectionHeader(stringResource(R.string.settings_section_other))
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoArrowRow(
                    title = stringResource(R.string.settings_disclaimer),
                    startAction = { PreferenceIcon(Icons.Rounded.Info) },
                    onClick = { showDisclaimer = true },
                )
                MiaoArrowRow(
                    title = stringResource(R.string.settings_privacy),
                    summary = stringResource(R.string.settings_privacy_summary),
                    startAction = { PreferenceIcon(Icons.Rounded.Security) },
                    onClick = onOpenPrivacy,
                )
            }

            Spacer(Modifier.height(14.dp))
            MiaoSectionHeader(stringResource(R.string.settings_section_about))
            MiaoCard(modifier = Modifier.fillMaxWidth()) {
                MiaoArrowRow(
                    title = stringResource(R.string.settings_about),
                    summary = stringResource(R.string.version_summary, BuildConfig.VERSION_NAME),
                    startAction = { PreferenceIcon(Icons.Rounded.Info) },
                    onClick = onOpenAbout,
                )
                MiaoArrowRow(
                    title = stringResource(R.string.settings_get_updates),
                    startAction = { PreferenceIcon(Icons.Rounded.Info) },
                    onClick = {
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/Chinesebg/QQMeowAssistantX")),
                        )
                    },
                )
                MiaoArrowRow(
                    title = stringResource(R.string.settings_language),
                    startAction = { PreferenceIcon(Icons.Rounded.TagFaces) },
                    onClick = {
                        val now = System.currentTimeMillis()
                        if (now - lastLanguageTap > 1500) languageTapCount = 0
                        lastLanguageTap = now
                        languageTapCount++
                        if (languageTapCount >= 7) {
                            languageTapCount = 0
                            onOpenEasterEgg()
                        } else {
                            Toast.makeText(context, R.string.toast_language_wip, Toast.LENGTH_SHORT).show()
                        }
                    },
                )
            }
        }
    }

    AiSettingsDialog(show = showAiDialog, onDismiss = { showAiDialog = false })
    MiaoDialog(
        show = showDisclaimer,
        title = stringResource(R.string.disclaimer_title),
        onDismissRequest = { showDisclaimer = false },
        maxBodyHeight = 460.dp,
    ) {
        MiaoText(
            text = stringResource(R.string.disclaimer_message_plain),
            modifier = Modifier.fillMaxWidth(),
            fontSize = 13.sp,
            lineHeight = 20.sp,
            color = MiaoTheme.colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(14.dp))
        MiaoTextButton(
            text = stringResource(R.string.close),
            onClick = { showDisclaimer = false },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun AiSettingsDialog(show: Boolean, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val ai = remember { AiConfig.load(context) }
    var baseUrl by remember { mutableStateOf(ai.baseUrl) }
    var apiKey by remember { mutableStateOf(ai.apiKey) }
    var model by remember { mutableStateOf(ai.model) }
    var temperature by remember { mutableStateOf(ai.temperature) }

    MiaoDialog(
        show = show,
        title = stringResource(R.string.settings_ai),
        onDismissRequest = onDismiss,
        maxBodyHeight = 500.dp,
    ) {
        MiaoTextField(
            value = baseUrl,
            onValueChange = { baseUrl = it },
            modifier = Modifier.fillMaxWidth(),
            label = stringResource(R.string.ai_base_url),
        )
        Spacer(Modifier.height(8.dp))
        MiaoTextField(
            value = apiKey,
            onValueChange = { apiKey = it },
            modifier = Modifier.fillMaxWidth(),
            label = stringResource(R.string.ai_api_key),
        )
        Spacer(Modifier.height(8.dp))
        MiaoTextField(
            value = model,
            onValueChange = { model = it },
            modifier = Modifier.fillMaxWidth(),
            label = stringResource(R.string.ai_model),
        )
        Spacer(Modifier.height(8.dp))
        MiaoSliderRow(
            value = temperature,
            onValueChange = { temperature = it },
            title = stringResource(R.string.ai_temperature),
            valueText = String.format(java.util.Locale.US, "%.2f", temperature),
            valueRange = 0f..2f,
        )
        Spacer(Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            MiaoTextButton(
                text = stringResource(R.string.cancel),
                onClick = onDismiss,
                modifier = Modifier.weight(1f),
            )
            Spacer(Modifier.width(12.dp))
            MiaoTextButton(
                text = stringResource(R.string.save),
                onClick = {
                    val updated = AiConfig()
                    updated.baseUrl = baseUrl.trim().ifEmpty { AiConfig.DEFAULT_BASE_URL }
                    updated.apiKey = apiKey.trim()
                    updated.model = model.trim().ifEmpty { AiConfig.DEFAULT_MODEL }
                    updated.temperature = temperature
                    updated.save(context)
                    onDismiss()
                },
                modifier = Modifier.weight(1f),
                primary = true,
            )
        }
    }
}
