package com.feraxhp.ktheme.settings

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.Immutable

import com.feraxhp.ktheme.PaletteStyles


/**
 * Configurable UI copy for all KTheme settings components and screens.
 *
 * Defaults to English; override via [LocalThemeSettingsStrings] or pass a customized
 * instance directly to any component to localize or tailor labels.
 */
@Immutable
data class ThemeSettingsStrings(
    val screenTitle: String = "Theme & Appearance",
    val screenSubtitle: String = "Customize colors, contrast, and motion",
    val openSettingsTitle: String = "Theme & Appearance",
    val openSettingsDescription: String = "Colors, dark mode & Material style",
    val closeAction: String = "Done",
    val backAction: String = "Back",

    val sectionPreview: String = "Live Preview",
    val sectionAppearance: String = "Appearance",
    val sectionColors: String = "Color Palette",
    val sectionOverrides: String = "Role Overrides",
    val sectionExpressive: String = "Palette & Contrast",

    val themeModeTitle: String = "Theme Mode",
    val themeModeSystem: String = "System",
    val themeModeDark: String = "Dark",
    val themeModeLight: String = "Light",

    val dynamicColorTitle: String = "Dynamic Color",
    val dynamicColorSubtitle: String = "Extract palette from system wallpaper",
    val dynamicColorUnsupported: String = "Requires Android 12+ system wallpaper support",

    val amoledTitle: String = "Pure Black (AMOLED)",
    val amoledSubtitle: String = "True black backgrounds in dark mode",

    val animationTitle: String = "Animated Transitions",
    val animationSubtitle: String = "Smoothly interpolate theme color changes",

    val seedColorTitle: String = "Seed Color",
    val seedColorSubtitle: String = "Primary source color for palette generation",
    val customColorLabel: String = "Custom",

    val overridesTitle: String = "Custom Color Roles",
    val overridesSubtitle: String = "Override generated Material color roles",
    val autoLabel: String = "Auto",
    val overrideActiveLabel: String = "Custom",
    val resetRoleAction: String = "Reset to auto",

    val primaryColorTitle: String = "Primary",
    val secondaryColorTitle: String = "Secondary",
    val tertiaryColorTitle: String = "Tertiary",
    val neutralColorTitle: String = "Neutral",
    val neutralVariantColorTitle: String = "Neutral Variant",
    val errorColorTitle: String = "Error",

    val paletteStyleTitle: String = "Palette Style",
    val paletteStyleSubtitle: String = "Harmonic algorithm used to build tonal palettes",
    val cmfTertiarySeedTitle: String = "CMF Secondary Seed",
    val cmfTertiarySeedSubtitle: String = "Optional second seed for tertiary & error palettes",

    val contrastTitle: String = "Contrast Level",
    val contrastSubtitle: String = "Adjust foreground and surface separation",
    val contrastReduced: String = "Reduced",
    val contrastDefault: String = "Default",
    val contrastMedium: String = "Medium",
    val contrastHigh: String = "High",

    val colorSpecTitle: String = "Color Specification",
    val colorSpecSubtitle: String = "Material Design color token algorithm",
    val colorSpecCmfNote: String = "CMF always uses the 2026 specification",
    val colorSpecDefault: String = "Auto",
    val colorSpec2021: String = "2021",
    val colorSpec2025: String = "2025",
    val colorSpec2026: String = "2026",

    val platformTitle: String = "Target Platform",
    val platformSubtitle: String = "Surface tones and contrast curves for phone or watch",
    val platformPhone: String = "Phone",
    val platformWatch: String = "Watch",

    val resetAllTitle: String = "Reset to Defaults",
    val resetAllSubtitle: String = "Restore all theme settings to initial values",

    val previewHeadline: String = "Expressive Theme",
    val previewBody: String = "Preview surfaces, typography, and accent roles in real time.",
    val previewPrimaryAction: String = "Primary",
    val previewSecondaryAction: String = "Tonal",
) {
    fun styleLabel(style: PaletteStyles): String = when (style) {
        PaletteStyles.TonalSpot  -> "Tonal Spot"
        PaletteStyles.Neutral    -> "Neutral"
        PaletteStyles.Vibrant    -> "Vibrant"
        PaletteStyles.Expressive -> "Expressive"
        PaletteStyles.Rainbow    -> "Rainbow"
        PaletteStyles.FruitSalad -> "Fruit Salad"
        PaletteStyles.Monochrome -> "Monochrome"
        PaletteStyles.Fidelity   -> "Fidelity"
        PaletteStyles.Content    -> "Content"
        PaletteStyles.Cmf        -> "CMF"
    }

    fun specLabel(spec: Spec): String = when (spec) {
        Spec.Default   -> colorSpecDefault
        Spec.SPEC_2021 -> colorSpec2021
        Spec.SPEC_2025 -> colorSpec2025
        Spec.SPEC_2026 -> colorSpec2026
    }

    fun platformLabel(platform: ThemePlatform): String = when (platform) {
        ThemePlatform.Phone -> platformPhone
        ThemePlatform.Watch -> platformWatch
    }
}

val LocalThemeSettingsStrings = staticCompositionLocalOf { ThemeSettingsStrings() }
