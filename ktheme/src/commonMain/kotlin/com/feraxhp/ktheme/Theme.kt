package com.feraxhp.ktheme


import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.staticCompositionLocalOf
import com.feraxhp.ktheme.internal.toAmoled
import com.materialkolor.DynamicMaterialTheme
import com.materialkolor.rememberDynamicMaterialThemeState


val LocalThemeIsDark = staticCompositionLocalOf { mutableStateOf(true) }
val LocalThemeSettings = staticCompositionLocalOf<DynamicThemeSettings> {
    error("No se detectó DynamicThemeSettings. Asegúrate de envolver tu contenido en DynamicTheme { ... }")
}

@Composable
fun DynamicTheme(
    baseColor: Int? = null,
    content: @Composable () -> Unit
) {

    val scope = rememberCoroutineScope()
    val dts: DynamicThemeSettings = remember { DynamicThemeSettings(scope, baseColor = baseColor) }

    val seedColor by dts.seedColor.collectAsState()
    val secondary by dts.secondary.collectAsState()
    val tertiary by dts.tertiary.collectAsState()
    val neutral by dts.neutral.collectAsState()
    val neutralVariant by dts.neutralVariant.collectAsState()
    val error by dts.error.collectAsState()
    val theme by dts.theme.collectAsState()
    val useDynamicColor by dts.useDynamicColor.collectAsState()
    val useAmoled by dts.useAmoled.collectAsState()
    val style by dts.style.collectAsState()
    val contrastLevel by dts.contrastLevel.collectAsState()
    val spec by dts.colorSpec.collectAsState()
    val hasAnimation by dts.hasAnimation.collectAsState()

    val systemIsDark = isSystemInDarkTheme()
    val isDarkState = remember(key1 = theme) { mutableStateOf(theme ?: systemIsDark) }

    val androidScheme = if (useDynamicColor) { getColorScheme(isDarkState.value) } else null

    val modifiedScheme: ColorScheme? =
        if(useAmoled && androidScheme != null && isDarkState.value) toAmoled(androidScheme)
        else androidScheme

    val dynamicThemeState = rememberDynamicMaterialThemeState(
        seedColor = modifiedScheme?.primary ?: seedColor,
        isDark = isDarkState.value,
        isAmoled = useAmoled,
        primary = modifiedScheme?.primary,
        secondary = modifiedScheme?.secondary ?: secondary,
        tertiary = modifiedScheme?.tertiary ?: tertiary,
        neutral = neutral,
        neutralVariant = neutralVariant,
        error = modifiedScheme?.error ?: error,
        style = style.paletteStyle,
        contrastLevel = contrastLevel,
        specVersion = spec.spec,
        //platform = false,
    )

    SystemAppearance(isDarkState.value)

    CompositionLocalProvider(
        LocalThemeIsDark provides isDarkState,
        LocalThemeSettings provides dts
    ) {
        DynamicMaterialTheme(
            state = dynamicThemeState,
            animate = hasAnimation,
            content = { Surface { content() } }
        )
    }
}


@Composable
internal expect fun SystemAppearance(isDark: Boolean)

@Composable
internal expect fun getColorScheme(isDark: Boolean): ColorScheme?
