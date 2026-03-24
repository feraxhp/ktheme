package com.feraxhp.ktheme.settings

import androidx.compose.ui.graphics.Color
import com.feraxhp.ktheme.PaletteStyles
import com.materialkolor.Contrast
import kotlinx.coroutines.flow.MutableStateFlow
import kotlin.reflect.KClass
import kotlin.reflect.KType

sealed class SettingKey<T>(val type: SavableTypes, val key: String) {
    object seedColor       : SettingKey<Color>         (SavableTypes.INT_COLOR, "TSSEEDCOLOR")
    object secondary       : SettingKey<Color?>        (SavableTypes.INT_COLOR, "TSECONDARY")
    object tertiary        : SettingKey<Color?>        (SavableTypes.INT_COLOR, "TSTERTIARY")
    object neutral         : SettingKey<Color?>        (SavableTypes.INT_COLOR, "TSNEUTRAL")
    object neutralVariant  : SettingKey<Color?>        (SavableTypes.INT_COLOR, "TSNEUTRALVARIANT")
    object error           : SettingKey<Color?>        (SavableTypes.INT_COLOR, "TERROR")
    object theme           : SettingKey<Boolean?>      (SavableTypes.BOOLEAN, "TSTHEME")
    object useDynamicColor : SettingKey<Boolean>       (SavableTypes.BOOLEAN, "TSUSEDYNAMICCOLOR")
    object useAmoled       : SettingKey<Boolean>       (SavableTypes.BOOLEAN, "TSUSEAMOLED")
    object style           : SettingKey<PaletteStyles> (SavableTypes.STRING, "TSSTYLE")
    object contrastLevel   : SettingKey<Double>        (SavableTypes.DOUBLE, "TSCONTRASTLEVEL")
    object spec            : SettingKey<Spec>          (SavableTypes.STRING, "TSCOLORSPEC")
    object hasAnimation    : SettingKey<Boolean>       (SavableTypes.BOOLEAN, "TSHASANIMATION")
}

enum class SavableTypes {
    BOOLEAN,
    STRING,
    DOUBLE,
    INT_COLOR,
}

internal class Tsettings {
    val data: Map<SettingKey<*>, MutableStateFlow<*>> = mapOf(
        SettingKey.seedColor to MutableStateFlow(Color(0X4C662B)),
        SettingKey.secondary to MutableStateFlow<Color?>(null),
        SettingKey.tertiary to MutableStateFlow<Color?>(null),
        SettingKey.neutral to MutableStateFlow<Color?>(null),
        SettingKey.neutralVariant to MutableStateFlow<Color?>(null),
        SettingKey.error to MutableStateFlow<Color?>(null),
        SettingKey.theme to MutableStateFlow<Boolean?>(null),
        SettingKey.useDynamicColor to MutableStateFlow(true),
        SettingKey.useAmoled to MutableStateFlow(false),
        SettingKey.style to MutableStateFlow(PaletteStyles.TonalSpot),
        SettingKey.contrastLevel to MutableStateFlow(Contrast.Default.value),
        SettingKey.spec to MutableStateFlow(Spec.Default),
        SettingKey.hasAnimation to MutableStateFlow(true),
    )

    @Suppress("UNCHECKED_CAST")
    inline fun <reified T> getFlow(key: SettingKey<T>): MutableStateFlow<T> {
        return data[key] as MutableStateFlow<T>
    }
}

