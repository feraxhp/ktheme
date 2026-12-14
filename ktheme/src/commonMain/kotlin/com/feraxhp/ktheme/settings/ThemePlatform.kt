package com.feraxhp.ktheme.settings

import com.materialkolor.dynamiccolor.DynamicScheme


/**
 * Target device platform used by [DynamicScheme] to select surface tones and contrast curves
 * under [Spec.SPEC_2025] and [Spec.SPEC_2026].
 */
enum class ThemePlatform(val platform: DynamicScheme.Platform) {
    Phone(DynamicScheme.Platform.PHONE),
    Watch(DynamicScheme.Platform.WATCH);

    companion object {
        val Default: ThemePlatform = Phone
    }
}
