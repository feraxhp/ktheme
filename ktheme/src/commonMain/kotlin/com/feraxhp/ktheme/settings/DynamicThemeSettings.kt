package com.feraxhp.ktheme

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.Color

import com.russhwolf.settings.Settings
import com.materialkolor.Contrast

import com.feraxhp.ktheme.settings.DEFAULT_SEED_COLOR
import com.feraxhp.ktheme.settings.ThemePlatform
import com.feraxhp.ktheme.settings.SavableTypes
import com.feraxhp.ktheme.settings.SettingKey
import com.feraxhp.ktheme.settings.Tsettings
import com.feraxhp.ktheme.settings.Spec


/**
 * Reactive, persistent controller for all theme configuration options in KTheme.
 *
 * Reads initial values from multiplatform settings on creation and writes updates
 * asynchronously using the supplied [scope].
 */
class DynamicThemeSettings(
    private val scope: CoroutineScope,
    baseColor: Int? = null,
) {
    private val _settings        = Tsettings()
    private val settings         = Settings()
    private val defaultSeedColor = normalizeSeedColor(baseColor)

    val seedColor       get() = _settings.getFlow(SettingKey.seedColor)
    val primary         get() = _settings.getFlow(SettingKey.primary)
    val secondary       get() = _settings.getFlow(SettingKey.secondary)
    val tertiary        get() = _settings.getFlow(SettingKey.tertiary)
    val neutral         get() = _settings.getFlow(SettingKey.neutral)
    val neutralVariant  get() = _settings.getFlow(SettingKey.neutralVariant)
    val error           get() = _settings.getFlow(SettingKey.error)
    val cmfTertiarySeed get() = _settings.getFlow(SettingKey.cmfTertiarySeed)
    val theme           get() = _settings.getFlow(SettingKey.theme)
    val useDynamicColor get() = _settings.getFlow(SettingKey.useDynamicColor)
    val useAmoled       get() = _settings.getFlow(SettingKey.useAmoled)
    val style           get() = _settings.getFlow(SettingKey.style)
    val contrastLevel   get() = _settings.getFlow(SettingKey.contrastLevel)
    val colorSpec       get() = _settings.getFlow(SettingKey.spec)
    val platform        get() = _settings.getFlow(SettingKey.platform)
    val hasAnimation    get() = _settings.getFlow(SettingKey.hasAnimation)

    init {
        _settings.data.forEach { (settingKey, stateFlow) ->
            val key = settingKey.key
            val value = when (settingKey.type) {
                SavableTypes.BOOLEAN   -> settings.getBooleanOrNull(key)
                SavableTypes.STRING    -> settings.getStringOrNull(key)
                SavableTypes.DOUBLE    -> settings.getDoubleOrNull(key)
                SavableTypes.INT_COLOR -> settings.getIntOrNull(key)?.let { Color(it) }
            }

            @Suppress("UNCHECKED_CAST")
            when {
                settingKey is SettingKey.seedColor && value == null -> {
                    setSeedColor(defaultSeedColor)
                }

                settingKey is SettingKey.style && value is String -> {
                    val parsed = runCatching { PaletteStyles.valueOf(value) }.getOrDefault(PaletteStyles.TonalSpot)
                    (stateFlow as MutableStateFlow<PaletteStyles>).value = parsed
                }

                settingKey is SettingKey.spec && value is String -> {
                    val parsed = runCatching { Spec.valueOf(value) }.getOrDefault(Spec.Default)
                    (stateFlow as MutableStateFlow<Spec>).value = parsed
                }

                settingKey is SettingKey.platform && value is String -> {
                    val parsed = runCatching { ThemePlatform.valueOf(value) }.getOrDefault(ThemePlatform.Default)
                    (stateFlow as MutableStateFlow<ThemePlatform>).value = parsed
                }

                value != null -> {
                    (stateFlow as MutableStateFlow<Any?>).value = value
                }
            }
        }
    }

    fun setSeedColor(value: Color, onComplete: () -> Unit = {})             = updateConfig(SettingKey.seedColor, value, onComplete)
    fun setPrimaryColor(value: Color?, onComplete: () -> Unit = {})         = updateConfig(SettingKey.primary, value, onComplete)
    fun setSecondaryColor(value: Color?, onComplete: () -> Unit = {})       = updateConfig(SettingKey.secondary, value, onComplete)
    fun setTertiaryColor(value: Color?, onComplete: () -> Unit = {})        = updateConfig(SettingKey.tertiary, value, onComplete)
    fun setNeutralColor(value: Color?, onComplete: () -> Unit = {})         = updateConfig(SettingKey.neutral, value, onComplete)
    fun setNeutralVariantColor(value: Color?, onComplete: () -> Unit = {})  = updateConfig(SettingKey.neutralVariant, value, onComplete)
    fun setErrorColor(value: Color?, onComplete: () -> Unit = {})           = updateConfig(SettingKey.error, value, onComplete)
    fun setCmfTertiarySeed(value: Color?, onComplete: () -> Unit = {})      = updateConfig(SettingKey.cmfTertiarySeed, value, onComplete)
    fun setTheme(value: Boolean?, onComplete: () -> Unit = {})              = updateConfig(SettingKey.theme, value, onComplete)
    fun setUseDynamicColor(value: Boolean, onComplete: () -> Unit = {})     = updateConfig(SettingKey.useDynamicColor, value, onComplete)
    fun setUseAmoled(value: Boolean, onComplete: () -> Unit = {})           = updateConfig(SettingKey.useAmoled, value, onComplete)
    fun setStyle(value: PaletteStyles, onComplete: () -> Unit = {})         = updateConfig(SettingKey.style, value, onComplete)
    fun setContrastLevel(value: Double, onComplete: () -> Unit = {})        = updateConfig(SettingKey.contrastLevel, value, onComplete)
    fun setColorSpec(value: Spec, onComplete: () -> Unit = {})              = updateConfig(SettingKey.spec, value, onComplete)
    fun setPlatform(value: ThemePlatform, onComplete: () -> Unit = {})      = updateConfig(SettingKey.platform, value, onComplete)
    fun setHasAnimation(value: Boolean, onComplete: () -> Unit = {})        = updateConfig(SettingKey.hasAnimation, value, onComplete)

    /**
     * Resets every persisted theme setting back to its library default.
     */
    fun resetToDefaults(onComplete: () -> Unit = {}) {
        val updates: List<Pair<SettingKey<*>, Any?>> = listOf(
            SettingKey.seedColor       to defaultSeedColor,
            SettingKey.primary         to null,
            SettingKey.secondary       to null,
            SettingKey.tertiary        to null,
            SettingKey.neutral         to null,
            SettingKey.neutralVariant  to null,
            SettingKey.error           to null,
            SettingKey.cmfTertiarySeed to null,
            SettingKey.theme           to null,
            SettingKey.useDynamicColor to true,
            SettingKey.useAmoled       to false,
            SettingKey.style           to PaletteStyles.TonalSpot,
            SettingKey.contrastLevel   to Contrast.Default.value,
            SettingKey.spec            to Spec.Default,
            SettingKey.platform        to ThemePlatform.Default,
            SettingKey.hasAnimation    to true,
        )

        @Suppress("UNCHECKED_CAST")
        updates.forEach { (key, value) ->
            (_settings.getFlow(key as SettingKey<Any?>)).value = value
        }

        scope.launch {
            updates.forEach { (key, value) -> persistConfig(key, value) }
        }.invokeOnCompletion { onComplete() }
    }

    private inline fun <reified T> updateConfig(
        setting: SettingKey<T>,
        value: T,
        crossinline onComplete: () -> Unit = {},
    ) {
        val flow = _settings.getFlow(setting)
        flow.value = value

        scope.launch {
            persistConfig(setting, value)
        }.invokeOnCompletion { onComplete() }
    }

    private fun persistConfig(setting: SettingKey<*>, value: Any?) {
        val key = setting.key
        if (value == null) {
            settings.remove(key)
            return
        }
        when (setting.type) {
            SavableTypes.BOOLEAN   -> settings.putBoolean(key, value as Boolean)
            SavableTypes.STRING    -> settings.putString(key, (value as Enum<*>).name)
            SavableTypes.DOUBLE    -> settings.putDouble(key, value as Double)
            SavableTypes.INT_COLOR -> settings.putInt(key, (value as Color).toArgb())
        }
    }

    private fun normalizeSeedColor(baseColor: Int?): Color {
        if (baseColor == null) return DEFAULT_SEED_COLOR
        val opaqueArgb = if ((baseColor ushr 24) == 0) baseColor or (0xFF shl 24) else baseColor
        return Color(opaqueArgb)
    }
}
