package com.example.u7e5f3218e9

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.accessibility.AccessibilityManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.u7e5f3218e9.config.AppConfig
import com.example.u7e5f3218e9.config.ConfigRepository
import com.example.u7e5f3218e9.ui.DisclaimerDialog
import com.example.u7e5f3218e9.ui.LocalGlassBackdrop
import com.example.u7e5f3218e9.ui.LiquidGlassParams
import com.example.u7e5f3218e9.ui.MiaoAssistantApp
import com.example.u7e5f3218e9.ui.MiaoAssistantTheme
import com.example.u7e5f3218e9.ui.MiaoGlass
import com.example.u7e5f3218e9.ui.MiaoTheme
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.blur.layerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop

/**
 * The app's only Activity. Theme, design language and palette all change inside this one
 * Compose host; the backdrop below is re-recorded when the theme changes so every glass
 * surface samples the same themed background.
 */
class MainActivity : ComponentActivity() {
    private lateinit var configRepository: ConfigRepository
    private var config by mutableStateOf(AppConfig())
    private var serviceEnabled by mutableStateOf(false)
    private var showDisclaimer by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        configRepository = ConfigRepository(this)
        config = configRepository.load()
        serviceEnabled = isAccessibilityServiceEnabled()
        showDisclaimer = PrivacyManager.shouldShowDisclaimer(this)

        setContent {
            val currentConfig = config
            val backgroundBitmap = remember(currentConfig.backgroundUri) {
                loadBackgroundBitmap(currentConfig.backgroundUri)
            }
            MiaoAssistantTheme(
                themeMode = currentConfig.themeMode,
                palette = currentConfig.palette,
                useMonet = currentConfig.useMonet,
                designLanguage = currentConfig.designLanguage,
                liquidGlassEnabled = currentConfig.liquidGlassEnabled,
                glassParams = LiquidGlassParams(
                    cornerRadius = currentConfig.glassCornerRadius.dp,
                    blurRadius = currentConfig.glassBlurRadius.dp,
                    refractionHeight = currentConfig.glassRefractionHeight.dp,
                    refractionAmount = currentConfig.glassRefractionAmount.dp,
                    chromaticAberration = currentConfig.glassChromaticAberration / 100f,
                ),
            ) {
                val glassActive = MiaoGlass.active
                val backgroundBaseColor = MiaoTheme.colors.background
                val backgroundBackdrop = if (glassActive) {
                    rememberLayerBackdrop {
                        drawRect(backgroundBaseColor)
                        drawContent()
                    }
                } else {
                    null
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MiaoTheme.colors.background),
                ) {
                    CompositionLocalProvider(LocalGlassBackdrop provides backgroundBackdrop) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .then(
                                    if (backgroundBackdrop != null) {
                                        Modifier.layerBackdrop(backgroundBackdrop)
                                    } else {
                                        Modifier
                                    },
                                ),
                        ) {
                            ThemeBackground(
                                bitmap = backgroundBitmap,
                                brightness = currentConfig.backgroundBrightness,
                                blurRadius = currentConfig.backgroundBlur,
                            )
                        }

                        // Miuix popups (dropdowns etc.) need a Scaffold-provided popup host.
                        // The scaffold itself is transparent and has no insets, so it does not
                        // participate in the page layout.
                        Scaffold(
                            containerColor = Color.Transparent,
                            contentWindowInsets = WindowInsets(0, 0, 0, 0),
                        ) { _ ->
                            MiaoAssistantApp(
                                config = currentConfig,
                                serviceEnabled = serviceEnabled,
                                onConfigChange = ::saveConfig,
                                onOpenAccessibilitySettings = ::openAccessibilitySettings,
                                onInvalidRules = { count ->
                                    Toast.makeText(
                                        this@MainActivity,
                                        getString(R.string.toast_invalid_rules, count),
                                        Toast.LENGTH_SHORT,
                                    ).show()
                                },
                            )
                        }
                    }

                    if (showDisclaimer) {
                        DisclaimerDialog(
                            show = true,
                            onAgree = {
                                PrivacyManager.markAccepted(this@MainActivity)
                                showDisclaimer = false
                            },
                            onDisagree = { finish() },
                        )
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        config = configRepository.load()
        serviceEnabled = isAccessibilityServiceEnabled()
    }

    private fun saveConfig(updated: AppConfig) {
        config = updated
        configRepository.save(updated)
    }

    private fun isAccessibilityServiceEnabled(): Boolean {
        return try {
            val manager = getSystemService(ACCESSIBILITY_SERVICE) as? AccessibilityManager ?: return false
            manager.getEnabledAccessibilityServiceList(-1).any { info ->
                info.resolveInfo?.serviceInfo?.packageName == packageName
            }
        } catch (_: Exception) {
            false
        }
    }

    private fun openAccessibilitySettings() {
        try {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        } catch (_: Exception) {
            Toast.makeText(this, R.string.toast_cannot_open_settings, Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadBackgroundBitmap(uri: String?): Bitmap? {
        if (uri.isNullOrEmpty()) return null
        return try {
            contentResolver.openInputStream(Uri.parse(uri))?.use(BitmapFactory::decodeStream)
        } catch (_: Exception) {
            null
        }
    }
}

@androidx.compose.runtime.Composable
private fun ThemeBackground(
    bitmap: Bitmap?,
    brightness: Int,
    blurRadius: Int,
) {
    if (bitmap != null) {
        BackgroundArtwork(bitmap = bitmap, brightness = brightness, blurRadius = blurRadius)
        return
    }
    val colors = MiaoTheme.colors
    val palette = MiaoTheme.palette
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    0f to colors.primaryContainer.copy(alpha = 0.42f),
                    0.52f to colors.background,
                    1f to colors.secondaryContainer.copy(alpha = 0.26f),
                ),
            ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(palette.accent.copy(alpha = 0.14f), Color.Transparent),
                        radius = 1100f,
                        center = Offset(860f, 220f),
                    ),
                ),
        )
        Canvas(modifier = Modifier.fillMaxSize()) {
            val maxRadius = size.minDimension
            drawCircle(
                color = colors.primary.copy(alpha = 0.16f),
                radius = maxRadius * 0.58f,
                center = Offset(size.width * 0.92f, size.height * 0.16f),
            )
            drawCircle(
                color = colors.secondaryContainer.copy(alpha = 0.32f),
                radius = maxRadius * 0.42f,
                center = Offset(size.width * 0.06f, size.height * 0.58f),
            )
            drawCircle(
                color = colors.primaryContainer.copy(alpha = 0.28f),
                radius = maxRadius * 0.20f,
                center = Offset(size.width * 0.72f, size.height * 0.82f),
            )
            drawCircle(
                color = palette.accent.copy(alpha = 0.10f),
                radius = maxRadius * 0.10f,
                center = Offset(size.width * 0.22f, size.height * 0.22f),
            )
            repeat(7) { i ->
                val x = size.width * (0.16f + 0.11f * i)
                val y = size.height * (0.34f + 0.06f * (i % 3))
                drawCircle(
                    color = colors.onBackground.copy(alpha = 0.055f),
                    radius = maxRadius * (0.012f + 0.006f * (i % 2)),
                    center = Offset(x, y),
                )
            }
        }
    }
}

@androidx.compose.runtime.Composable
private fun BackgroundArtwork(
    bitmap: Bitmap,
    brightness: Int,
    blurRadius: Int,
) {
    val modifier = Modifier
        .fillMaxSize()
        .then(if (blurRadius > 0) Modifier.blur(blurRadius.dp) else Modifier)
    Image(
        bitmap = bitmap.asImageBitmap(),
        contentDescription = null,
        modifier = modifier,
        contentScale = ContentScale.Crop,
        colorFilter = brightnessColorFilter(brightness),
    )
}

private fun brightnessColorFilter(brightness: Int): ColorFilter? {
    if (brightness == 0) return null
    val offset = brightness * 255f / 100f
    return ColorFilter.colorMatrix(
        ColorMatrix(
            floatArrayOf(
                1f, 0f, 0f, 0f, offset,
                0f, 1f, 0f, 0f, offset,
                0f, 0f, 1f, 0f, offset,
                0f, 0f, 0f, 1f, 0f,
            ),
        ),
    )
}
