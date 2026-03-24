package com.feraxhp.ktheme.settings

import com.materialkolor.dynamiccolor.ColorSpec


enum class Spec(val spec: ColorSpec.SpecVersion) {
    SPEC_2025(ColorSpec.SpecVersion.SPEC_2025),
    SPEC_2021(ColorSpec.SpecVersion.SPEC_2021),
    Default(ColorSpec.SpecVersion.Default),
}