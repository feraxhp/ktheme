package com.feraxhp.ktheme

import androidx.compose.ui.graphics.Color
import com.feraxhp.ktheme.settings.SavableTypes
import com.feraxhp.ktheme.settings.SettingKey
import com.feraxhp.ktheme.settings.Spec
import com.feraxhp.ktheme.settings.Tsettings
import com.russhwolf.settings.Settings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch


class DynamicThemeSettings(
    private val scope: CoroutineScope,
    baseColor: Int? = null,
) {
    private val _settings = Tsettings()
    private val settings = Settings()

    val seedColor        get() = _settings.getFlow(SettingKey.seedColor)
    val secondary        get() = _settings.getFlow(SettingKey.secondary)
    val tertiary         get() = _settings.getFlow(SettingKey.tertiary)
    val neutral          get() = _settings.getFlow(SettingKey.neutral)
    val neutralVariant   get() = _settings.getFlow(SettingKey.neutralVariant)
    val error            get() = _settings.getFlow(SettingKey.error)
    val theme            get() = _settings.getFlow(SettingKey.theme)
    val useDynamicColor  get() = _settings.getFlow(SettingKey.useDynamicColor)
    val useAmoled        get() = _settings.getFlow(SettingKey.useAmoled)
    val style            get() = _settings.getFlow(SettingKey.style)
    val contrastLevel    get() = _settings.getFlow(SettingKey.contrastLevel)
    val colorSpec        get() = _settings.getFlow(SettingKey.spec)
    val hasAnimation     get() = _settings.getFlow(SettingKey.hasAnimation)

    init {
        _settings.data.forEach { settingKey ->
            val key = settingKey.key.key
            val type = settingKey.key.type

            val value = when (type) {
                SavableTypes.BOOLEAN -> settings.getBooleanOrNull(key)
                SavableTypes.STRING -> settings.getStringOrNull(key)
                SavableTypes.DOUBLE -> settings.getDoubleOrNull(key)
                SavableTypes.INT_COLOR -> settings.getIntOrNull(key)?.let { Color(it) }
            }

            when {
                settingKey.key is SettingKey.seedColor && value == null -> this.setSeedColor(Color(baseColor ?: 0XF6FF00))
                settingKey.value.value is PaletteStyles && value != null  -> PaletteStyles.valueOf(value as String)
                settingKey.value.value is Spec && value != null  -> Spec.valueOf(value as String)
                value != null -> @Suppress("UNCHECKED_CAST")
                (settingKey.value as MutableStateFlow<Any?>).value = value
            }
        }
    }

    private inline fun <reified T> updateConfig(setting: SettingKey<T>, value: T, crossinline onComplete: () -> Unit = {}) {
        val flow = _settings.getFlow<T>(setting)
        flow.value = value

        scope.launch {
            val key = setting.key
            if (value == null) {
                settings.remove(key)
                return@launch
            }
            when (setting.type) {
                SavableTypes.BOOLEAN -> settings.putBoolean(key, value as Boolean)
                SavableTypes.STRING -> settings.putString(key, (value as Enum<*>).name)
                SavableTypes.DOUBLE -> settings.putDouble(key, value as Double)
                SavableTypes.INT_COLOR -> settings.putInt(key, (value as Color).value.toInt())
            }
        }.invokeOnCompletion { onComplete() }
    }

    fun setSeedColor(value: Color, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.seedColor, value, onComplete) }
    fun setSecondaryColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.secondary, value, onComplete) }
    fun setTertiaryColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.tertiary, value, onComplete) }
    fun setNeutralColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.neutral, value, onComplete) }
    fun setNeutralVariantColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.neutralVariant, value, onComplete) }
    fun setErrorColor(value: Color?, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.error, value, onComplete) }
    fun setTheme(value: Boolean?, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.theme, value, onComplete) }
    fun setUseDynamicColor(value: Boolean, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.useDynamicColor, value, onComplete) }
    fun setUseAmoled(value: Boolean, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.useAmoled, value, onComplete) }
    fun setStyle(value: PaletteStyles, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.style, value, onComplete) }
    fun setContrastLevel(value: Double, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.contrastLevel, value, onComplete) }
    fun setColorSpec(value: Spec, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.spec, value, onComplete) }
    fun setHasAnimation(value: Boolean, onComplete: () -> Unit = {}) { this.updateConfig(SettingKey.hasAnimation, value, onComplete) }
}