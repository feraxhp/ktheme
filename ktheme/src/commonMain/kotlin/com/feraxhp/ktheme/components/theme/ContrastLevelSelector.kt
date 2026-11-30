package com.feraxhp.ktheme.components.theme

import kotlin.math.roundToInt

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.feraxhp.ktheme.components.common.ExpressiveOuterCorner
import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.settings.ContrastPreset
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.LocalThemeSettings


/**
 * Expressive selector for Material 3 contrast level combining connected presets with an optional fine slider.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ContrastLevelSelector(
    modifier: Modifier = Modifier,
    showFineSlider: Boolean = true,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val contrastLevel by settings.contrastLevel.collectAsState()
    val activePreset = ContrastPreset.fromValueOrNull(contrastLevel)
    val presets = ContrastPreset.entries

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.contrastTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = strings.contrastSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                Spacer(Modifier.width(12.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                ) {
                    Text(
                        text = formatContrast(contrastLevel),
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
            ) {
                presets.forEachIndexed { index, preset ->
                    val buttonShapes = when (index) {
                        0                 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                        presets.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                        else              -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                    }
                    val label = when (preset) {
                        ContrastPreset.Reduced -> strings.contrastReduced
                        ContrastPreset.Default -> strings.contrastDefault
                        ContrastPreset.Medium  -> strings.contrastMedium
                        ContrastPreset.High    -> strings.contrastHigh
                    }

                    ToggleButton(
                        checked = preset == activePreset,
                        onCheckedChange = { if (it) settings.setContrastLevel(preset.value) },
                        shapes = buttonShapes,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(
                            text = label,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }
                }
            }

            if (showFineSlider) {
                Spacer(Modifier.height(8.dp))
                Slider(
                    value = contrastLevel.toFloat().coerceIn(-1f, 1f),
                    onValueChange = { raw ->
                        val snapped = (raw * 20f).roundToInt() / 20.0
                        settings.setContrastLevel(snapped)
                    },
                    valueRange = -1f..1f,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

private fun formatContrast(value: Double): String {
    val hundredths = (value * 100.0).roundToInt()
    val sign = if (hundredths > 0) "+" else if (hundredths < 0) "-" else ""
    val absVal = kotlin.math.abs(hundredths)
    val whole = absVal / 100
    val frac = (absVal % 100).toString().padStart(2, '0')
    return "$sign$whole.$frac"
}
