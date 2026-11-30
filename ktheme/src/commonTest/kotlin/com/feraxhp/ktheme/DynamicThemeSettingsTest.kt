package com.feraxhp.ktheme

import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.AfterTest
import kotlin.test.Test

import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope

import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.Color

import com.russhwolf.settings.Settings
import com.materialkolor.Contrast

import com.feraxhp.ktheme.settings.DEFAULT_SEED_COLOR
import com.feraxhp.ktheme.settings.ContrastPreset
import com.feraxhp.ktheme.settings.Spec


@OptIn(ExperimentalCoroutinesApi::class)
class DynamicThemeSettingsTest {

    private fun newScope() = TestScope(UnconfinedTestDispatcher())

    @AfterTest
    fun clearPersistedSettings() {
        Settings().clear()
    }

    @Test
    fun persists_and_restores_colors_as_argb() {
        Settings().clear()
        val customSeed = Color(0xFF6750A4)
        val customSecondary = Color(0xFF006B5E)

        val writer = DynamicThemeSettings(newScope())
        writer.setSeedColor(customSeed)
        writer.setSecondaryColor(customSecondary)

        val reader = DynamicThemeSettings(newScope())
        assertEquals(customSeed.toArgb(), reader.seedColor.value.toArgb())
        assertEquals(customSecondary.toArgb(), reader.secondary.value?.toArgb())
    }

    @Test
    fun persists_and_restores_palette_style_and_spec() {
        Settings().clear()

        val writer = DynamicThemeSettings(newScope())
        writer.setStyle(PaletteStyles.Expressive)
        writer.setColorSpec(Spec.SPEC_2025)
        writer.setContrastLevel(Contrast.High.value)
        writer.setUseAmoled(true)
        writer.setTheme(true)

        val reader = DynamicThemeSettings(newScope())
        assertEquals(PaletteStyles.Expressive, reader.style.value)
        assertEquals(Spec.SPEC_2025, reader.colorSpec.value)
        assertEquals(Contrast.High.value, reader.contrastLevel.value)
        assertEquals(true, reader.useAmoled.value)
        assertEquals(true, reader.theme.value)
    }

    @Test
    fun reset_to_defaults_restores_initial_values() {
        Settings().clear()
        val settings = DynamicThemeSettings(newScope())

        settings.setSeedColor(Color(0xFFB3261E))
        settings.setTertiaryColor(Color(0xFF3F51B5))
        settings.setStyle(PaletteStyles.Vibrant)
        settings.setColorSpec(Spec.SPEC_2021)
        settings.setContrastLevel(Contrast.Medium.value)
        settings.setUseAmoled(true)
        settings.setHasAnimation(false)
        settings.setTheme(false)

        var completed = false
        settings.resetToDefaults { completed = true }

        val restored = DynamicThemeSettings(newScope())
        assertEquals(true, completed)
        assertEquals(DEFAULT_SEED_COLOR.toArgb(), settings.seedColor.value.toArgb())
        assertEquals(DEFAULT_SEED_COLOR.toArgb(), restored.seedColor.value.toArgb())
        assertNull(settings.tertiary.value)
        assertNull(restored.tertiary.value)
        assertEquals(PaletteStyles.TonalSpot, restored.style.value)
        assertEquals(Spec.Default, restored.colorSpec.value)
        assertEquals(Contrast.Default.value, restored.contrastLevel.value)
        assertEquals(false, restored.useAmoled.value)
        assertEquals(true, restored.hasAnimation.value)
        assertNull(restored.theme.value)
    }

    @Test
    fun contrast_preset_matches_exact_and_near_values() {
        assertEquals(ContrastPreset.Default, ContrastPreset.fromValueOrNull(0.0))
        assertEquals(ContrastPreset.Medium, ContrastPreset.fromValueOrNull(0.502))
        assertEquals(ContrastPreset.High, ContrastPreset.fromValueOrNull(1.0))
        assertNull(ContrastPreset.fromValueOrNull(0.25))
    }
}
