package com.example.u7e5f3218e9.config

/**
 * The design language is a presentation choice only. It is independent from the colour
 * preset and from the light/dark mode, and both values are applied without recreating
 * the Activity.
 */
enum class DesignLanguage(val storedValue: String) {
    MIUIX("miuix"),
    MATERIAL3("material3");

    companion object {
        fun fromStored(value: String?): DesignLanguage = when (value) {
            "material", "material3" -> MATERIAL3
            "miuix" -> MIUIX
            else -> MIUIX
        }
    }
}
