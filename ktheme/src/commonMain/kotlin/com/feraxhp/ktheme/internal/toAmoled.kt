package com.feraxhp.ktheme.internal


import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color

internal fun toAmoled(colorScheme: ColorScheme): ColorScheme {
    return colorScheme.copy(
        background = Color.Black,
        onBackground = Color.White,
        surface = Color.Black,
        onSurface = Color.White,
    )
}