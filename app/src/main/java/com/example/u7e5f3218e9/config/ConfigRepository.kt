package com.example.u7e5f3218e9.config

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.u7e5f3218e9.CatConfig

class ConfigRepository(context: Context) {
    private val appContext = context.applicationContext
    private val catPrefs = appContext.getSharedPreferences(CAT_PREFS, Context.MODE_PRIVATE)
    private val uiPrefs = appContext.getSharedPreferences(UI_PREFS, Context.MODE_PRIVATE)
    private val themePrefs = appContext.getSharedPreferences(THEME_PREFS, Context.MODE_PRIVATE)
    private val bgPrefs = appContext.getSharedPreferences(BG_PREFS, Context.MODE_PRIVATE)

    fun load(): AppConfig = AppConfig(
        enabled = catPrefs.getBoolean(KEY_ENABLED, true),
        processingMode = ProcessingMode.fromStored(catPrefs.getString(CatConfig.KEY_PROCESSING_MODE, null)),
        engineMode = catPrefs.getString(CatConfig.KEY_ENGINE_MODE, CatConfig.MODE_ENGINE_RULE)
            ?: CatConfig.MODE_ENGINE_RULE,
        attitude = catPrefs.getString(CatConfig.KEY_ATTITUDE, CatConfig.DEFAULT_ATTITUDE)
            ?: CatConfig.DEFAULT_ATTITUDE,
        intensity = catPrefs.getString(CatConfig.KEY_INTENSITY, CatConfig.DEFAULT_INTENSITY)
            ?: CatConfig.DEFAULT_INTENSITY,
        enableSentenceSuffix = catPrefs.getBoolean(CatConfig.KEY_TAIL_ENABLED, false),
        sentenceSuffix = catPrefs.getString(CatConfig.KEY_TAIL_TEXT, "喵").orEmpty().ifEmpty { "喵" },
        enableRandomEmoticon = catPrefs.getBoolean(CatConfig.KEY_EMOTICON_ENABLED, false),
        customEmoticons = parseNonBlankLines(catPrefs.getString(CatConfig.KEY_CUSTOM_EMOTICONS, null)),
        rules = parseRules(catPrefs.getString(CatConfig.KEY_RULES, null)).first,
        appScopeMode = AppScopeMode.fromStored(catPrefs.getString(KEY_APP_SCOPE_MODE, null)),
        scopedPackages = catPrefs.getStringSet(KEY_SCOPED_PACKAGES, emptySet()).orEmpty(),
        inputWriteMode = InputWriteMode.ACCESSIBILITY,
        keepAliveEnabled = false,
        rootKeepAliveEnabled = false,
        themeMode = ThemeMode.fromStored(themePrefs.getString(KEY_THEME_MODE, null)),
        useMonet = uiPrefs.getBoolean(KEY_USE_MONET, false),
        designLanguage = DesignLanguage.fromStored(
            uiPrefs.getString(KEY_DESIGN_LANGUAGE, uiPrefs.getString(KEY_UI_STYLE, null)),
        ),
        liquidGlassEnabled = uiPrefs.getBoolean(KEY_LIQUID_GLASS, true),
        predictiveBackEnabled = uiPrefs.getBoolean(KEY_PREDICTIVE_BACK, true),
        glassCornerRadius = uiPrefs.getInt(KEY_GLASS_CORNER, 24).coerceIn(0, 48),
        glassBlurRadius = uiPrefs.getInt(KEY_GLASS_BLUR, 18).coerceIn(0, 40),
        glassRefractionHeight = uiPrefs.getInt(KEY_GLASS_REFRACTION_HEIGHT, 14).coerceIn(0, 40),
        glassRefractionAmount = uiPrefs.getInt(KEY_GLASS_REFRACTION_AMOUNT, 22).coerceIn(0, 48),
        glassChromaticAberration = uiPrefs.getInt(KEY_GLASS_CHROMATIC, 0).coerceIn(0, 100),
        themeColor = ThemePalette.fromStored(themePrefs.getString(KEY_THEME_COLOR, null)).storedValue,
        backgroundUri = bgPrefs.getString(KEY_BG_URI, "") ?: "",
        backgroundBlur = bgPrefs.getInt(KEY_BG_BLUR, 0),
        backgroundBrightness = bgPrefs.getInt(KEY_BG_BRIGHTNESS, 0),
        fixedBottomBar = uiPrefs.getBoolean(KEY_FIXED_BOTTOM_BAR, true),
        aiToastEnabled = uiPrefs.getBoolean(KEY_AI_TOAST, true),
    )

    fun save(config: AppConfig, synchronous: Boolean = false) {
        catPrefs.edit(commit = synchronous) {
            putBoolean(KEY_ENABLED, config.enabled)
            putString(CatConfig.KEY_PROCESSING_MODE, config.processingMode.storedValue)
            putString(CatConfig.KEY_ENGINE_MODE, config.engineMode)
            putString(CatConfig.KEY_ATTITUDE, config.attitude)
            putString(CatConfig.KEY_INTENSITY, config.intensity)
            putBoolean(CatConfig.KEY_TAIL_ENABLED, config.enableSentenceSuffix)
            putString(CatConfig.KEY_TAIL_TEXT, config.sentenceSuffix.ifEmpty { "喵" })
            putBoolean(CatConfig.KEY_EMOTICON_ENABLED, config.enableRandomEmoticon)
            putString(CatConfig.KEY_CUSTOM_EMOTICONS, config.customEmoticons.joinToString("\n"))
            putString(CatConfig.KEY_RULES, config.rules.joinToString("\n") { it.serialize() })
            putString(KEY_APP_SCOPE_MODE, config.appScopeMode.storedValue)
            putStringSet(KEY_SCOPED_PACKAGES, config.scopedPackages)
        }
        themePrefs.edit(commit = synchronous) {
            putString(KEY_THEME_MODE, config.themeMode.storedValue)
            putString(KEY_THEME_COLOR, ThemePalette.fromStored(config.themeColor).storedValue)
        }
        bgPrefs.edit(commit = synchronous) {
            putString(KEY_BG_URI, config.backgroundUri)
            putInt(KEY_BG_BLUR, config.backgroundBlur.coerceIn(0, 50))
            putInt(KEY_BG_BRIGHTNESS, config.backgroundBrightness.coerceIn(-100, 100))
        }
        uiPrefs.edit(commit = synchronous) {
            putBoolean(KEY_USE_MONET, config.useMonet)
            putString(KEY_DESIGN_LANGUAGE, config.designLanguage.storedValue)
            putBoolean(KEY_LIQUID_GLASS, config.liquidGlassEnabled)
            putBoolean(KEY_PREDICTIVE_BACK, config.predictiveBackEnabled)
            putInt(KEY_GLASS_CORNER, config.glassCornerRadius.coerceIn(0, 48))
            putInt(KEY_GLASS_BLUR, config.glassBlurRadius.coerceIn(0, 40))
            putInt(KEY_GLASS_REFRACTION_HEIGHT, config.glassRefractionHeight.coerceIn(0, 40))
            putInt(KEY_GLASS_REFRACTION_AMOUNT, config.glassRefractionAmount.coerceIn(0, 48))
            putInt(KEY_GLASS_CHROMATIC, config.glassChromaticAberration.coerceIn(0, 100))
            putBoolean(KEY_FIXED_BOTTOM_BAR, config.fixedBottomBar)
            putBoolean(KEY_AI_TOAST, config.aiToastEnabled)
        }
    }

    fun registerListener(onConfigChanged: (AppConfig) -> Unit): SharedPreferences.OnSharedPreferenceChangeListener {
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, _ ->
            onConfigChanged(load())
        }
        catPrefs.registerOnSharedPreferenceChangeListener(listener)
        uiPrefs.registerOnSharedPreferenceChangeListener(listener)
        themePrefs.registerOnSharedPreferenceChangeListener(listener)
        bgPrefs.registerOnSharedPreferenceChangeListener(listener)
        return listener
    }

    fun unregisterListener(listener: SharedPreferences.OnSharedPreferenceChangeListener) {
        catPrefs.unregisterOnSharedPreferenceChangeListener(listener)
        uiPrefs.unregisterOnSharedPreferenceChangeListener(listener)
        themePrefs.unregisterOnSharedPreferenceChangeListener(listener)
        bgPrefs.unregisterOnSharedPreferenceChangeListener(listener)
    }

    companion object {
        private const val CAT_PREFS = "cat_config"
        private const val UI_PREFS = "ui_settings"
        private const val THEME_PREFS = "ui_config"
        private const val BG_PREFS = "background_config"
        private const val KEY_ENABLED = "enabled"
        private const val KEY_APP_SCOPE_MODE = "app_scope_mode"
        private const val KEY_SCOPED_PACKAGES = "scoped_packages"
        private const val KEY_THEME_MODE = "night_mode"
        private const val KEY_THEME_COLOR = "theme"
        private const val KEY_USE_MONET = "use_monet"
        private const val KEY_LIQUID_GLASS = "liquid_glass"
        private const val KEY_PREDICTIVE_BACK = "predictive_back"
        private const val KEY_GLASS_CORNER = "glass_corner_radius"
        private const val KEY_GLASS_BLUR = "glass_blur_radius"
        private const val KEY_GLASS_REFRACTION_HEIGHT = "glass_refraction_height"
        private const val KEY_GLASS_REFRACTION_AMOUNT = "glass_refraction_amount"
        private const val KEY_GLASS_CHROMATIC = "glass_chromatic_aberration"
        private const val KEY_DESIGN_LANGUAGE = "design_language"
        // Old Material/Miuix switch from 1.2.x; migrated into [DesignLanguage].
        private const val KEY_UI_STYLE = "ui_style"
        private const val KEY_FIXED_BOTTOM_BAR = "fixed_bottom_bar"
        private const val KEY_AI_TOAST = "ai_toast"
        private const val KEY_BG_URI = "bg_uri"
        private const val KEY_BG_BLUR = "bg_blur"
        private const val KEY_BG_BRIGHTNESS = "bg_brightness"

        fun parseRules(value: String?): Pair<List<ReplacementRule>, Int> {
            var invalidCount = 0
            val rules = value.orEmpty().lineSequence().mapNotNull { line ->
                if (line.isBlank()) return@mapNotNull null
                ReplacementRule.parse(line) ?: run {
                    invalidCount += 1
                    null
                }
            }.toList()
            return rules to invalidCount
        }

        fun seedDefaultRules(existingRules: List<ReplacementRule>): List<ReplacementRule> {
            val existingSources = existingRules.mapTo(mutableSetOf(), ReplacementRule::from)
            return AppConfig.DEFAULT_RULES.filterNot { it.from in existingSources } + existingRules
        }

        fun parseNonBlankLines(value: String?): List<String> = value.orEmpty()
            .lineSequence()
            .map(String::trim)
            .filter(String::isNotEmpty)
            .distinct()
            .toList()
    }
}
