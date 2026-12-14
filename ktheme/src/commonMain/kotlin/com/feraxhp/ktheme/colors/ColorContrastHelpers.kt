package com.feraxhp.ktheme.colors

import kotlin.math.roundToInt

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color

import com.materialkolor.material3.LocalDynamicMaterialThemeSeed
import com.materialkolor.material3.ktx.harmonizeWithPrimary
import com.materialkolor.ktx.rememberTonalPalette
import com.materialkolor.ktx.hasEnoughContrast
import com.materialkolor.ktx.ContrastThreshold
import com.materialkolor.palettes.TonalPalette
import com.materialkolor.ktx.contrastRatio
import com.materialkolor.ktx.onTone
import com.materialkolor.ktx.toHct
import com.materialkolor.ktx.from


private const val MIN_TONE = 0
private const val MAX_TONE = 100

/**
 * Computes the WCAG relative luminance contrast ratio between this color and [other].
 */
@Stable
fun Color.wcagContrastRatio(other: Color): Double = contrastRatio(other)

/**
 * Returns `true` when this foreground color satisfies [threshold] against [background].
 */
@Stable
fun Color.meetsWcagContrast(
    background: Color,
    threshold: ContrastThreshold = ContrastThreshold.WcagAaNormalText,
): Boolean = hasEnoughContrast(other = background, threshold = threshold)

/**
 * Picks a readable content color from this color's own tonal ramp targeting [threshold].
 */
@Stable
fun Color.readableOnColor(
    threshold: ContrastThreshold = ContrastThreshold.WcagAaNormalText,
): Color {
    val tone = toHct().tone.roundToInt().coerceIn(MIN_TONE, MAX_TONE)
    return TonalPalette.from(this).onTone(tone = tone, threshold = threshold)
}

/**
 * Shifts this color's hue towards the active Material theme's `primary` color so custom accents
 * blend naturally with the current dynamic palette.
 */
@Composable
fun Color.harmonizedWithTheme(
    matchSaturation: Boolean = false,
): Color = MaterialTheme.colorScheme.harmonizeWithPrimary(
    color           = this,
    matchSaturation = matchSaturation,
)

/**
 * Remembers a [TonalPalette] built from [seed] and harmonized with [harmonizeWith]
 * (the active dynamic theme seed by default).
 */
@Composable
fun rememberHarmonizedTonalPalette(
    seed: Color,
    harmonizeWith: Color? = LocalDynamicMaterialThemeSeed.current,
): TonalPalette = rememberTonalPalette(seed = seed, harmonizeWith = harmonizeWith)
