package com.example.u7e5f3218e9.config

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.example.u7e5f3218e9.R
import top.yukonga.miuix.kmp.theme.ThemePaletteStyle

/**
 * Curated colour presets. Each preset is a single HCT seed plus a palette style, and
 * is independent from the Miuix/Material3 design-language switch.
 */
enum class ThemePalette(
    val storedValue: String,
    @StringRes val labelRes: Int,
    val seed: Color,
    val paletteStyle: ThemePaletteStyle,
) {
    PEACH(
        storedValue = "peach",
        labelRes = R.string.theme_palette_peach,
        seed = Color(0xFFEFA9B8),
        paletteStyle = ThemePaletteStyle.TonalSpot,
    ),
    WHALE(
        storedValue = "whale",
        labelRes = R.string.theme_palette_whale,
        seed = Color(0xFF5B8DEF),
        paletteStyle = ThemePaletteStyle.TonalSpot,
    ),
    MOSS(
        storedValue = "moss",
        labelRes = R.string.theme_palette_moss,
        seed = Color(0xFF7FAE86),
        paletteStyle = ThemePaletteStyle.TonalSpot,
    ),
    SUNSET(
        storedValue = "sunset",
        labelRes = R.string.theme_palette_sunset,
        seed = Color(0xFFF0A06B),
        paletteStyle = ThemePaletteStyle.Expressive,
    ),
    STAR(
        storedValue = "star",
        labelRes = R.string.theme_palette_star,
        seed = Color(0xFF9B86E8),
        paletteStyle = ThemePaletteStyle.TonalSpot,
    ),
    MILK_TEA(
        storedValue = "milk_tea",
        labelRes = R.string.theme_palette_milk_tea,
        seed = Color(0xFFC3A184),
        paletteStyle = ThemePaletteStyle.Neutral,
    ),
    INK(
        storedValue = "ink",
        labelRes = R.string.theme_palette_ink,
        seed = Color(0xFF7A808A),
        paletteStyle = ThemePaletteStyle.Neutral,
    ),
    FESTIVE(
        storedValue = "festive",
        labelRes = R.string.theme_palette_festive,
        seed = Color(0xFFD05A5A),
        paletteStyle = ThemePaletteStyle.Vibrant,
    ),
    ;

    val accent: Color get() = seed

    companion object {
        fun fromStored(value: String?): ThemePalette = when (value) {
            "red" -> FESTIVE
            "blue", "whale" -> WHALE
            "green" -> MOSS
            "pink" -> PEACH
            "fish_blue" -> PEACH
            else -> entries.firstOrNull { it.storedValue == value } ?: PEACH
        }

        val default: ThemePalette = PEACH
    }
}
