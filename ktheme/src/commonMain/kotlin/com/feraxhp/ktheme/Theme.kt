package com.feraxhp.ktheme

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Typography
import androidx.compose.material3.Surface
import androidx.compose.material3.Shapes
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember

import com.materialkolor.rememberDynamicMaterialThemeState
import com.materialkolor.DynamicMaterialTheme

import com.feraxhp.ktheme.internal.toAmoled


val LocalThemeIsDark           = staticCompositionLocalOf { mutableStateOf(true) }
val LocalDynamicColorSupported = staticCompositionLocalOf { false }
val LocalThemeSettings         = staticCompositionLocalOf<DynamicThemeSettings> {
    error("DynamicThemeSettings not found. Wrap your content in DynamicTheme { ... }.")
}

/**
 * Root theme provider that binds persisted [DynamicThemeSettings] to a Material 3 Expressive
 * theme hierarchy powered by MaterialKolor.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DynamicTheme(
    baseColor: Int? = null,
    shapes: Shapes? = null,
    typography: Typography? = null,
    content: @Composable () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val dts = remember { DynamicThemeSettings(scope, baseColor = baseColor) }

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
    val isDarkState = remember(theme, systemIsDark) { mutableStateOf(theme ?: systemIsDark) }
    val dynamicSupported = isDynamicColorSupported()

    val androidScheme = if (useDynamicColor && dynamicSupported) getColorScheme(isDarkState.value) else null
    val modifiedScheme: ColorScheme? =
        if (useAmoled && androidScheme != null && isDarkState.value) toAmoled(androidScheme)
        else androidScheme

    val dynamicThemeState = rememberDynamicMaterialThemeState(
        seedColor      = modifiedScheme?.primary ?: seedColor,
        isDark         = isDarkState.value,
        isAmoled       = useAmoled,
        primary        = modifiedScheme?.primary,
        secondary      = modifiedScheme?.secondary ?: secondary,
        tertiary       = modifiedScheme?.tertiary ?: tertiary,
        neutral        = neutral,
        neutralVariant = neutralVariant,
        error          = modifiedScheme?.error ?: error,
        style          = style.paletteStyle,
        contrastLevel  = contrastLevel,
        specVersion    = spec.spec,
    )

    SystemAppearance(isDarkState.value)

    CompositionLocalProvider(
        LocalThemeIsDark           provides isDarkState,
        LocalThemeSettings         provides dts,
        LocalDynamicColorSupported provides dynamicSupported,
    ) {
        DynamicMaterialTheme(
            state   = dynamicThemeState,
            animate = hasAnimation,
        ) {
            MaterialExpressiveTheme(
                colorScheme  = MaterialTheme.colorScheme,
                motionScheme = MotionScheme.expressive(),
                shapes       = shapes ?: MaterialTheme.shapes,
                typography   = typography ?: MaterialTheme.typography,
            ) {
                Surface { content() }
            }
        }
    }
}


@Composable
internal expect fun SystemAppearance(isDark: Boolean)

@Composable
internal expect fun getColorScheme(isDark: Boolean): ColorScheme?

expect fun isDynamicColorSupported(): Boolean
