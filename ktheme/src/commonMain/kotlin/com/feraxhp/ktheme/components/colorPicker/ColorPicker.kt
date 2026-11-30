package com.feraxhp.ktheme.components.colorPicker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

import com.github.skydoves.colorpicker.compose.rememberColorPickerController
import com.github.skydoves.colorpicker.compose.ColorPickerController
import com.github.skydoves.colorpicker.compose.BrightnessSlider
import com.github.skydoves.colorpicker.compose.HsvColorPicker
import com.github.skydoves.colorpicker.compose.ColorEnvelope
import com.github.skydoves.colorpicker.compose.AlphaSlider
import com.github.skydoves.colorpicker.compose.AlphaTile

import com.feraxhp.ktheme.icons.ThemeIcons
import com.feraxhp.ktheme.icons.theme.Palette


/**
 * Icon button trigger that opens an expressive HSV color picker dialog.
 */
@Composable
fun ColorPicker(
    modifier: Modifier = Modifier,
    initialColor: Color = Color.Transparent,
    enabled: Boolean = true,
    showAlpha: Boolean = true,
    onColorChange: (Color) -> Unit,
) {
    var openColorPicker by remember { mutableStateOf(false) }

    IconButton(
        modifier = modifier.sizeIn(minWidth = 24.dp, minHeight = 24.dp),
        enabled = enabled,
        onClick = { openColorPicker = true },
    ) {
        Icon(
            imageVector = ThemeIcons.Palette,
            contentDescription = null,
            modifier = Modifier.sizeIn(minWidth = 24.dp, minHeight = 24.dp),
        )
    }

    ColorPickerPopUp(
        onDismissRequest = { openColorPicker = false },
        openDialog = openColorPicker,
        onColorChange = onColorChange,
        initialColor = initialColor,
        showAlpha = showAlpha,
    )
}

/**
 * Material 3 Expressive modal dialog hosting an HSV color wheel, alpha/brightness sliders,
 * and a live hex badge.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ColorPickerPopUp(
    onDismissRequest: () -> Unit = {},
    initialColor: Color,
    onColorChange: (Color) -> Unit,
    openDialog: Boolean,
    controller: ColorPickerController? = null,
    title: String = "Pick Color",
    confirmLabel: String = "Done",
    showAlpha: Boolean = true,
) {
    if (!openDialog) return

    val activeController = controller ?: rememberColorPickerController()
    var currentColor by remember(initialColor, openDialog) { mutableStateOf(initialColor) }

    Dialog(onDismissRequest = onDismissRequest) {
        AnimatedVisibility(
            visible = true,
            enter = fadeIn(MaterialTheme.motionScheme.fastEffectsSpec()) + scaleIn(
                initialScale = 0.92f,
                animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
            ),
            exit = fadeOut() + scaleOut(targetScale = 0.92f),
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(min = 260.dp, max = 360.dp)
                    .heightIn(min = 320.dp, max = 470.dp),
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 6.dp,
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.padding(20.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(18.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(currentColor)
                                    .border(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.outlineVariant,
                                        shape = RoundedCornerShape(6.dp),
                                    ),
                            )
                            Text(
                                text = currentColor.toHexString(),
                                style = MaterialTheme.typography.labelMedium,
                                fontFamily = FontFamily.Monospace,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }

                    HsvColorPicker(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        controller = activeController,
                        initialColor = initialColor,
                        onColorChanged = { (color, _, fromUser): ColorEnvelope ->
                            if (fromUser) {
                                currentColor = color
                                onColorChange(color)
                            }
                        },
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(if (showAlpha) 76.dp else 52.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        EditColor(
                            modifier = Modifier
                                .size(if (showAlpha) 76.dp else 52.dp)
                                .clip(RoundedCornerShape(if (showAlpha) 18.dp else 14.dp))
                                .border(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.outlineVariant,
                                    shape = RoundedCornerShape(if (showAlpha) 18.dp else 14.dp),
                                ),
                            controller = activeController,
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            if (showAlpha) {
                                AlphaSlider(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(34.dp),
                                    controller = activeController,
                                    initialColor = initialColor,
                                )
                            }
                            BrightnessSlider(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(34.dp),
                                controller = activeController,
                                initialColor = initialColor,
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                    ) {
                        FilledTonalButton(
                            onClick = onDismissRequest,
                            shape = RoundedCornerShape(16.dp),
                        ) {
                            Text(confirmLabel)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EditColor(
    modifier: Modifier = Modifier,
    controller: ColorPickerController,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        AlphaTile(
            modifier = Modifier.fillMaxSize(),
            controller = controller,
        )
    }
}

internal fun Color.toHexString(): String {
    val rgb = toArgb() and 0x00FFFFFF
    return "#${rgb.toString(16).uppercase().padStart(6, '0')}"
}
