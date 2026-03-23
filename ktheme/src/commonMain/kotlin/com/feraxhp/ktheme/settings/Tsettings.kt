package com.feraxhp.ktheme.settings

import androidx.compose.ui.graphics.Color
import com.feraxhp.ktheme.PaletteStyles
import com.materialkolor.Contrast
import kotlinx.coroutines.flow.MutableStateFlow

enum class ThemeSettings(val key: String) {
    seedColor("TSSEEDCOLOR"),
    secondary("TSECONDARY"),
    tertiary("TTERTIARY"),
    error("TERROR"),
    theme("TSTHEME"),
    useDynamicColor("TSUSEDYNAMICCOLOR"),
    useAmoled("TSUSEAMOLED"),
    style("TSSTYLE"),
    contrastLevel("TSCONTRASTLEVEL"),
    extendedFidelity("TSEXTENDEDFIDELITY"),
    hasAnimation("TSHASANIMATION"),
}

internal class Tsettings {
    val data: Map<ThemeSettings, MutableStateFlow<out Any?>> = mapOf(
        ThemeSettings.seedColor to MutableStateFlow(Color(0X4C662B)),
        ThemeSettings.secondary to MutableStateFlow<Color?>(null),
        ThemeSettings.tertiary to MutableStateFlow<Color?>(null),
        ThemeSettings.error to MutableStateFlow<Color?>(null),
        ThemeSettings.theme to MutableStateFlow<Boolean?>(null),
        ThemeSettings.useDynamicColor to MutableStateFlow(true),
        ThemeSettings.useAmoled to MutableStateFlow(false),
        ThemeSettings.style to MutableStateFlow(PaletteStyles.TonalSpot),
        ThemeSettings.contrastLevel to MutableStateFlow(Contrast.Default.value),
        ThemeSettings.extendedFidelity to MutableStateFlow(false),
        ThemeSettings.hasAnimation to MutableStateFlow(true)
    )

    @Suppress("UNCHECKED_CAST")
    fun <T> getFlow(setting: ThemeSettings): MutableStateFlow<T> {
        return data[setting] as MutableStateFlow<T>
    }
}

