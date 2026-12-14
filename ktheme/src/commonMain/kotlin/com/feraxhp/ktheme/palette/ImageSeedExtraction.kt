package com.feraxhp.ktheme.palette

import kotlin.coroutines.CoroutineContext

import kotlinx.coroutines.Dispatchers

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Color

import com.materialkolor.palette.rememberPainterThemeColor
import com.materialkolor.palette.rememberThemeColors
import com.materialkolor.palette.rememberThemeColor
import com.materialkolor.palette.themeColorOrNull
import com.materialkolor.palette.themeColors
import com.materialkolor.palette.themeColor
import com.kmpalette.loader.ImageBitmapLoader
import com.kmpalette.loader.ByteArrayLoader
import com.kmpalette.palette.graphics.Palette
import com.kmpalette.rememberPaletteState
import com.kmpalette.DEFAULT_CACHE_SIZE

import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.LocalThemeSettings


private const val DEFAULT_EXTRACTED_COLORS = 4

/**
 * Extracts and remembers the highest-ranked theme seed color from [input] using [loader].
 *
 * Image decoding and quantization run off the main thread; [fallback] is returned until extraction
 * completes.
 */
@Composable
fun <T : Any> rememberSeedColorFromImage(
    loader: ImageBitmapLoader<T>,
    input: T,
    fallback: Color = MaterialTheme.colorScheme.primary,
    filter: Boolean = true,
    cacheSize: Int = DEFAULT_CACHE_SIZE,
    coroutineContext: CoroutineContext = Dispatchers.Default,
    builder: Palette.Builder.() -> Unit = {},
): Color = rememberThemeColor(
    loader           = loader,
    input            = input,
    fallback         = fallback,
    filter           = filter,
    cacheSize        = cacheSize,
    coroutineContext = coroutineContext,
    builder          = builder,
)

/**
 * Extracts and remembers up to [desired] ranked theme seed colors from [input] using [loader].
 */
@Composable
fun <T : Any> rememberSeedColorsFromImage(
    loader: ImageBitmapLoader<T>,
    input: T,
    fallback: Color = MaterialTheme.colorScheme.primary,
    desired: Int = DEFAULT_EXTRACTED_COLORS,
    filter: Boolean = true,
    cacheSize: Int = DEFAULT_CACHE_SIZE,
    coroutineContext: CoroutineContext = Dispatchers.Default,
    builder: Palette.Builder.() -> Unit = {},
): List<Color> = rememberThemeColors(
    loader           = loader,
    input            = input,
    fallback         = fallback,
    desired          = desired,
    filter           = filter,
    cacheSize        = cacheSize,
    coroutineContext = coroutineContext,
    builder          = builder,
)

/**
 * Extracts and remembers the best theme seed color from an [ImageBitmap] off the main thread.
 */
@Composable
fun rememberSeedColorFromImageBitmap(
    image: ImageBitmap,
    fallback: Color = MaterialTheme.colorScheme.primary,
    filter: Boolean = true,
    cacheSize: Int = DEFAULT_CACHE_SIZE,
    coroutineContext: CoroutineContext = Dispatchers.Default,
    builder: Palette.Builder.() -> Unit = {},
): Color {
    val state = rememberPaletteState(cacheSize, coroutineContext, builder)

    LaunchedEffect(state, image) {
        state.generate(image)
    }

    return state.themeColor(fallback = fallback, filter = filter)
}

/**
 * Extracts and remembers up to [desired] ranked theme seed colors from an [ImageBitmap].
 */
@Composable
fun rememberSeedColorsFromImageBitmap(
    image: ImageBitmap,
    fallback: Color = MaterialTheme.colorScheme.primary,
    desired: Int = DEFAULT_EXTRACTED_COLORS,
    filter: Boolean = true,
    cacheSize: Int = DEFAULT_CACHE_SIZE,
    coroutineContext: CoroutineContext = Dispatchers.Default,
    builder: Palette.Builder.() -> Unit = {},
): List<Color> {
    val state = rememberPaletteState(cacheSize, coroutineContext, builder)

    LaunchedEffect(state, image) {
        state.generate(image)
    }

    return state.palette?.themeColors(fallback = fallback, desired = desired, filter = filter)
        ?: listOf(fallback)
}

/**
 * Extracts and remembers the best theme seed color from a [Painter] with an intrinsic size.
 */
@Composable
fun rememberSeedColorFromPainter(
    painter: Painter,
    fallback: Color = MaterialTheme.colorScheme.primary,
    filter: Boolean = true,
    cacheSize: Int = DEFAULT_CACHE_SIZE,
    coroutineContext: CoroutineContext = Dispatchers.Default,
    builder: Palette.Builder.() -> Unit = {},
): Color = rememberPainterThemeColor(
    painter          = painter,
    fallback         = fallback,
    filter           = filter,
    cacheSize        = cacheSize,
    coroutineContext = coroutineContext,
    builder          = builder,
)

/**
 * Extracts and remembers the best theme seed color from encoded image [bytes].
 */
@Composable
fun rememberSeedColorFromBytes(
    bytes: ByteArray,
    fallback: Color = MaterialTheme.colorScheme.primary,
    filter: Boolean = true,
    cacheSize: Int = DEFAULT_CACHE_SIZE,
    coroutineContext: CoroutineContext = Dispatchers.Default,
    builder: Palette.Builder.() -> Unit = {},
): Color = rememberThemeColor(
    loader           = ByteArrayLoader,
    input            = bytes,
    fallback         = fallback,
    filter           = filter,
    cacheSize        = cacheSize,
    coroutineContext = coroutineContext,
    builder          = builder,
)

/**
 * Side-effect composable that extracts a theme seed color from [image] and applies it to
 * [settings] once palette generation completes.
 *
 * When [disableDynamicColor] is `true`, Android system dynamic color is turned off so the
 * extracted seed color takes effect immediately.
 */
@Composable
fun ApplyImageSeedColor(
    image: ImageBitmap,
    disableDynamicColor: Boolean = true,
    filter: Boolean = true,
    cacheSize: Int = DEFAULT_CACHE_SIZE,
    coroutineContext: CoroutineContext = Dispatchers.Default,
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    builder: Palette.Builder.() -> Unit = {},
) {
    val state = rememberPaletteState(cacheSize, coroutineContext, builder)

    LaunchedEffect(state, image) {
        state.generate(image)
    }

    val extracted = state.palette?.themeColorOrNull(filter = filter)
    LaunchedEffect(extracted, settings, disableDynamicColor) {
        if (extracted == null) return@LaunchedEffect
        if (disableDynamicColor && settings.useDynamicColor.value) {
            settings.setUseDynamicColor(false)
        }
        settings.setSeedColor(extracted)
    }
}
