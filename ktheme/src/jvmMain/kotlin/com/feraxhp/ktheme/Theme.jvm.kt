package com.feraxhp.ktheme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable


@Composable
internal actual fun SystemAppearance(isDark: Boolean) = Unit

@Composable
internal actual fun getColorScheme(isDark: Boolean): ColorScheme? = null

actual fun isDynamicColorSupported(): Boolean = false
