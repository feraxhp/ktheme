package com.feraxhp.ktheme

import kotlin.test.assertEquals
import kotlin.test.Test

import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.settings.Spec


class ComposeTest {

    @Test
    fun strings_provide_expected_spec_and_style_labels() {
        val strings = ThemeSettingsStrings()

        assertEquals("Expressive", strings.styleLabel(PaletteStyles.Expressive))
        assertEquals("2025", strings.specLabel(Spec.SPEC_2025))
    }
}
