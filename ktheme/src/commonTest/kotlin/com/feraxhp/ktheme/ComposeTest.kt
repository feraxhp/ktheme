package com.feraxhp.ktheme

import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.Test

import androidx.compose.ui.graphics.Color

import com.materialkolor.PaletteStyle

import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemePlatform
import com.feraxhp.ktheme.settings.Spec


class ComposeTest {

    @Test
    fun strings_provide_expected_spec_style_and_platform_labels() {
        val strings = ThemeSettingsStrings()

        assertEquals("Expressive", strings.styleLabel(PaletteStyles.Expressive))
        assertEquals("CMF", strings.styleLabel(PaletteStyles.Cmf))
        assertEquals("2025", strings.specLabel(Spec.SPEC_2025))
        assertEquals("2026", strings.specLabel(Spec.SPEC_2026))
        assertEquals("Phone", strings.platformLabel(ThemePlatform.Phone))
        assertEquals("Watch", strings.platformLabel(ThemePlatform.Watch))
    }

    @Test
    fun cmf_style_attaches_optional_tertiary_seed() {
        val secondarySeed = Color(0xFF006B5E)

        val resolved = PaletteStyles.Cmf.toPaletteStyle(secondarySeed)

        val cmf = assertIs<PaletteStyle.Cmf>(resolved)
        assertEquals(secondarySeed, cmf.tertiarySeedColor)
    }
}
