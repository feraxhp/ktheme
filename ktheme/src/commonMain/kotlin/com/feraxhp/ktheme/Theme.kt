package com.feraxhp.ktheme

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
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

import com.materialkolor.material3.rememberDynamicMaterialThemeState
import com.materialkolor.material3.DynamicMaterialExpressiveTheme

import com.feraxhp.ktheme.colors.rememberSemanticColors
import com.feraxhp.ktheme.colors.LocalSemanticColors
import com.feraxhp.ktheme.settings.ThemePlatform


val LocalThemeIsDark           = staticCompositionLocalOf { mutableStateOf(true) }
val LocalDynamicColorSupported = staticCompositionLocalOf { false }
val LocalThemeSettings         = staticCompositionLocalOf<DynamicThemeSettings> {
    error("DynamicThemeSettings not found. Wrap your content in DynamicTheme { ... }.")
}

/**
 * Root theme provider that binds persisted [DynamicThemeSettings] to a Material 3 Expressive
 * theme hierarchy powered by MaterialKolor's [DynamicMaterialExpressiveTheme].
 *
 * Pass [platform] to lock the color scheme to a specific target (for example [ThemePlatform.Watch]
 * on Wear OS), or leave it `null` to follow the persisted [DynamicThemeSettings.platform] setting.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DynamicTheme(
    baseColor: Int? = null,
    shapes: Shapes? = null,
    typography: Typography? = null,
    motionScheme: MotionScheme = MotionScheme.expressive(),
    platform: ThemePlatform? = null,
    content: @Composable () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val dts = remember { DynamicThemeSettings(scope, baseColor = baseColor) }

    val seedColor by dts.seedColor.collectAsState()
    val primary by dts.primary.collectAsState()
    val secondary by dts.secondary.collectAsState()
    val tertiary by dts.tertiary.collectAsState()
    val neutral by dts.neutral.collectAsState()
    val neutralVariant by dts.neutralVariant.collectAsState()
    val error by dts.error.collectAsState()
    val cmfTertiarySeed by dts.cmfTertiarySeed.collectAsState()
    val theme by dts.theme.collectAsState()
    val useDynamicColor by dts.useDynamicColor.collectAsState()
    val useAmoled by dts.useAmoled.collectAsState()
    val style by dts.style.collectAsState()
    val contrastLevel by dts.contrastLevel.collectAsState()
    val spec by dts.colorSpec.collectAsState()
    val persistedPlatform by dts.platform.collectAsState()
    val hasAnimation by dts.hasAnimation.collectAsState()

    val systemIsDark = isSystemInDarkTheme()
    val isDarkState = remember(theme, systemIsDark) { mutableStateOf(theme ?: systemIsDark) }
    val dynamicSupported = isDynamicColorSupported()

    val androidScheme = if (useDynamicColor && dynamicSupported) getColorScheme(isDarkState.value) else null
    val effectiveSeed = androidScheme?.primary ?: seedColor
    val effectivePlatform = platform ?: persistedPlatform

    val dynamicThemeState = rememberDynamicMaterialThemeState(
        seedColor      = effectiveSeed,
        isDark         = isDarkState.value,
        isAmoled       = useAmoled,
        primary        = primary ?: androidScheme?.primary,
        secondary      = secondary ?: androidScheme?.secondary,
        tertiary       = tertiary ?: androidScheme?.tertiary,
        neutral        = neutral,
        neutralVariant = neutralVariant,
        error          = error ?: androidScheme?.error,
        style          = style.toPaletteStyle(cmfTertiarySeed),
        contrastLevel  = contrastLevel,
        specVersion    = spec.spec,
        platform       = effectivePlatform.platform,
    )

    val semanticColors = rememberSemanticColors(
        isDark        = isDarkState.value,
        harmonizeWith = effectiveSeed,
    )

    SystemAppearance(isDarkState.value)

    CompositionLocalProvider(
        LocalThemeIsDark           provides isDarkState,
        LocalThemeSettings         provides dts,
        LocalDynamicColorSupported provides dynamicSupported,
        LocalSemanticColors        provides semanticColors,
    ) {
        DynamicMaterialExpressiveTheme(
            state        = dynamicThemeState,
            motionScheme = motionScheme,
            shapes       = shapes ?: MaterialTheme.shapes,
            typography   = typography ?: MaterialTheme.typography,
            animate      = hasAnimation,
        ) {
            Surface { content() }
        }
    }
}


@Composable
internal expect fun SystemAppearance(isDark: Boolean)

@Composable
internal expect fun getColorScheme(isDark: Boolean): ColorScheme?

expect fun isDynamicColorSupported(): Boolean
