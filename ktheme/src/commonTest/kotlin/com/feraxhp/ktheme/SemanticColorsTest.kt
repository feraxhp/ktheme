package com.feraxhp.ktheme

import kotlin.test.assertNotEquals
import kotlin.test.assertTrue
import kotlin.test.Test

import androidx.compose.ui.graphics.Color

import com.materialkolor.ktx.ContrastThreshold

import com.feraxhp.ktheme.colors.DefaultSuccessSeed
import com.feraxhp.ktheme.colors.meetsWcagContrast
import com.feraxhp.ktheme.colors.wcagContrastRatio
import com.feraxhp.ktheme.colors.readableOnColor
import com.feraxhp.ktheme.colors.buildColorRole


class SemanticColorsTest {

    @Test
    fun built_color_role_meets_wcag_aa_in_light_and_dark_modes() {
        val lightRole = buildColorRole(
            seed          = DefaultSuccessSeed,
            isDark        = false,
            harmonizeWith = Color(0xFF6750A4),
        )
        val darkRole = buildColorRole(
            seed          = DefaultSuccessSeed,
            isDark        = true,
            harmonizeWith = Color(0xFF6750A4),
        )

        assertTrue(lightRole.onColor.meetsWcagContrast(lightRole.color))
        assertTrue(lightRole.onContainer.meetsWcagContrast(lightRole.container))
        assertTrue(darkRole.onColor.meetsWcagContrast(darkRole.color))
        assertTrue(darkRole.onContainer.meetsWcagContrast(darkRole.container))
    }

    @Test
    fun harmonization_shifts_role_towards_theme_seed() {
        val raw = buildColorRole(seed = DefaultSuccessSeed, isDark = false, harmonizeWith = null)
        val harmonized = buildColorRole(
            seed          = DefaultSuccessSeed,
            isDark        = false,
            harmonizeWith = Color(0xFFB3261E),
        )

        assertNotEquals(raw.color, harmonized.color)
    }

    @Test
    fun readable_on_color_clears_requested_contrast_threshold() {
        val lightSurface = Color(0xFFF3EDF7)
        val darkSurface = Color(0xFF1D1B20)

        val onLight = lightSurface.readableOnColor(ContrastThreshold.WcagAaNormalText)
        val onDark = darkSurface.readableOnColor(ContrastThreshold.WcagAaNormalText)

        assertTrue(onLight.wcagContrastRatio(lightSurface) >= ContrastThreshold.WcagAaNormalText.threshold)
        assertTrue(onDark.wcagContrastRatio(darkSurface) >= ContrastThreshold.WcagAaNormalText.threshold)
    }
}
