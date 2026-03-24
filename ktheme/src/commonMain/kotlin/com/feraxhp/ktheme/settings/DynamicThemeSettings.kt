package com.feraxhp.ktheme

import androidx.compose.ui.graphics.Color
import com.feraxhp.ktheme.settings.Spec
import com.feraxhp.ktheme.settings.ThemeSettings
import com.feraxhp.ktheme.settings.Tsettings
import com.russhwolf.settings.Settings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class DynamicThemeSettings(
    private val scope: CoroutineScope,
    baseColor: Int? = null,
) {
    private val _settings = Tsettings()
    private val settings = Settings()

    val seedColor get() = get<Color>(ThemeSettings.seedColor)
    val secondary get() = get<Color?>(ThemeSettings.secondary)
    val tertiary get() = get<Color?>(ThemeSettings.tertiary)
    val neutral get() = get<Color?>(ThemeSettings.neutral)
    val neutralVariant get() = get<Color?>(ThemeSettings.neutralVariant)
    val error get() = get<Color?>(ThemeSettings.error)
    val theme get() = get<Boolean?>(ThemeSettings.theme)
    val useDynamicColor get() = get<Boolean>(ThemeSettings.useDynamicColor)
    val useAmoled get() = get<Boolean>(ThemeSettings.useAmoled)
    val style get() = get<PaletteStyles>(ThemeSettings.style)
    val contrastLevel get() = get<Double>(ThemeSettings.contrastLevel)
    val colorSpec get() = get<Spec>(ThemeSettings.contrastLevel)
    val hasAnimation get() = get<Boolean>(ThemeSettings.hasAnimation)

    init {
        ThemeSettings.entries.forEach { setting ->
            val flow = _settings.getFlow<Any?>(setting)
            val key = setting.key
            val defaultValue = flow.value

            flow.value = when (defaultValue) {
                is Color -> Color(settings.getInt(key, baseColor ?: 0X4C662B))
                is Color? -> settings.getIntOrNull(key)?.let { Color(it) }
                is Boolean -> settings.getBoolean(key, defaultValue)
                is Boolean? -> settings.getBooleanOrNull(key)
                is Double -> settings.getDouble(key, defaultValue)
                is PaletteStyles -> PaletteStyles.valueOf(settings.getString(key, defaultValue.name))
                else -> defaultValue
            }
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun <T> get(setting: ThemeSettings): StateFlow<T> {
        return _settings.getFlow<T>(setting).asStateFlow()
    }

    private fun updateConfig(setting: ThemeSettings, value: Any?, onComplete: () -> Unit = {}) {
        val flow = _settings.getFlow<Any?>(setting)
        flow.value = value

        scope.launch {
            val key = setting.key
            when (value) {
                is Color -> settings.putInt(key, value.value.toInt())
                is Color? -> if (value == null) settings.remove(key) else settings.putInt(key, value.value.toInt())
                is Boolean? -> if (value == null) settings.remove(key) else settings.putBoolean(key, value)
                is Boolean -> settings.putBoolean(key, value)
                is Double -> settings.putDouble(key, value)
                is Enum<*> -> settings.putString(key, value.name)
            }
        }.invokeOnCompletion { onComplete() }
    }

    fun setSeedColor(value: Color, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.seedColor, value, onComplete) }
    fun setSecondaryColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.secondary, value, onComplete) }
    fun setTertiaryColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.tertiary, value, onComplete) }
    fun setNeutralColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.neutral, value, onComplete) }
    fun setNeutralVariantColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.neutralVariant, value, onComplete) }
    fun setErrorColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.error, value, onComplete) }
    fun setTheme(value: Boolean?, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.theme, value, onComplete) }
    fun setUseDynamicColor(value: Boolean, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.useDynamicColor, value, onComplete) }
    fun setUseAmoled(value: Boolean, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.useAmoled, value, onComplete) }
    fun setStyle(value: PaletteStyles, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.style, value, onComplete) }
    fun setContrastLevel(value: Double, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.contrastLevel, value, onComplete) }
    fun setColorSpec(value: Spec, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.spec, onComplete) }
    fun setHasAnimation(value: Boolean, onComplete: () -> Unit = {}) { this.updateConfig(ThemeSettings.hasAnimation, value, onComplete) }
}