package com.feraxhp.ktheme.colors

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color

import com.materialkolor.material3.LocalDynamicMaterialThemeSeed
import com.materialkolor.ktx.rememberTonalPalette
import com.materialkolor.ktx.ContrastThreshold
import com.materialkolor.palettes.TonalPalette
import com.materialkolor.ktx.harmonize
import com.materialkolor.ktx.toneColor
import com.materialkolor.ktx.onTone
import com.materialkolor.ktx.from

import com.feraxhp.ktheme.LocalThemeIsDark


private const val LIGHT_ACCENT_TONE    = 40
private const val LIGHT_CONTAINER_TONE = 90
private const val DARK_ACCENT_TONE     = 80
private const val DARK_CONTAINER_TONE  = 30

val DefaultSuccessSeed = Color(0xFF2E7D32)
val DefaultWarningSeed = Color(0xFFED6C02)
val DefaultInfoSeed    = Color(0xFF0288D1)

/**
 * Material 3 role family derived from a tonal palette, pairing accent and container backgrounds
 * with WCAG-checked foreground colors.
 */
@Immutable
data class ColorRole(
    val color: Color,
    val onColor: Color,
    val container: Color,
    val onContainer: Color,
)

/**
 * Standard semantic color roles (`success`, `warning`, `info`) harmonized with the active theme.
 */
@Immutable
data class SemanticColors(
    val success: ColorRole,
    val warning: ColorRole,
    val info: ColorRole,
)

val LocalSemanticColors = staticCompositionLocalOf {
    SemanticColors(
        success = buildColorRole(DefaultSuccessSeed, isDark = false),
        warning = buildColorRole(DefaultWarningSeed, isDark = false),
        info    = buildColorRole(DefaultInfoSeed, isDark = false),
    )
}

/**
 * Builds a [ColorRole] outside of composition from [seed], optionally harmonized towards
 * [harmonizeWith], using Material tonal steps for light or dark themes.
 */
fun buildColorRole(
    seed: Color,
    isDark: Boolean,
    harmonizeWith: Color? = null,
    threshold: ContrastThreshold = ContrastThreshold.WcagAaNormalText,
): ColorRole {
    val source = harmonizeWith?.let { seed.harmonize(it) } ?: seed
    return TonalPalette.from(source).toColorRole(isDark = isDark, threshold = threshold)
}

/**
 * Remembers a harmonized [ColorRole] generated from [seed] using MaterialKolor's tonal palette
 * and `onTone` WCAG contrast selection.
 */
@Composable
fun rememberHarmonizedColorRole(
    seed: Color,
    isDark: Boolean = LocalThemeIsDark.current.value,
    harmonizeWith: Color? = LocalDynamicMaterialThemeSeed.current,
    threshold: ContrastThreshold = ContrastThreshold.WcagAaNormalText,
): ColorRole {
    val palette = rememberTonalPalette(seed = seed, harmonizeWith = harmonizeWith)
    return remember(palette, isDark, threshold) {
        palette.toColorRole(isDark = isDark, threshold = threshold)
    }
}

/**
 * Remembers harmonized [SemanticColors] (`success`, `warning`, `info`) adapted to [isDark] and
 * shifted towards [harmonizeWith].
 */
@Composable
fun rememberSemanticColors(
    successSeed: Color = DefaultSuccessSeed,
    warningSeed: Color = DefaultWarningSeed,
    infoSeed: Color = DefaultInfoSeed,
    isDark: Boolean = LocalThemeIsDark.current.value,
    harmonizeWith: Color? = LocalDynamicMaterialThemeSeed.current,
    threshold: ContrastThreshold = ContrastThreshold.WcagAaNormalText,
): SemanticColors {
    val success = rememberHarmonizedColorRole(successSeed, isDark, harmonizeWith, threshold)
    val warning = rememberHarmonizedColorRole(warningSeed, isDark, harmonizeWith, threshold)
    val info    = rememberHarmonizedColorRole(infoSeed, isDark, harmonizeWith, threshold)

    return remember(success, warning, info) {
        SemanticColors(
            success = success,
            warning = warning,
            info    = info,
        )
    }
}

/**
 * Maps a [TonalPalette] to a [ColorRole] using standard Material accent and container tones.
 */
fun TonalPalette.toColorRole(
    isDark: Boolean,
    threshold: ContrastThreshold = ContrastThreshold.WcagAaNormalText,
): ColorRole {
    val accentTone    = if (isDark) DARK_ACCENT_TONE else LIGHT_ACCENT_TONE
    val containerTone = if (isDark) DARK_CONTAINER_TONE else LIGHT_CONTAINER_TONE

    return ColorRole(
        color       = toneColor(accentTone),
        onColor     = onTone(accentTone, threshold),
        container   = toneColor(containerTone),
        onContainer = onTone(containerTone, threshold),
    )
}
