package com.feraxhp.ktheme.settings

import kotlin.math.abs

import com.materialkolor.Contrast


/**
 * Standard Material 3 contrast presets mapped to their numeric [Contrast] values.
 */
enum class ContrastPreset(val value: Double) {
    Reduced(Contrast.Reduced.value),
    Default(Contrast.Default.value),
    Medium(Contrast.Medium.value),
    High(Contrast.High.value);

    companion object {
        fun fromValueOrNull(contrast: Double, tolerance: Double = 0.01): ContrastPreset? =
            entries.firstOrNull { abs(it.value - contrast) <= tolerance }
    }
}
