package com.feraxhp.ktheme.components.theme

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

import com.github.skydoves.colorpicker.compose.rememberColorPickerController

import com.feraxhp.ktheme.components.colorPicker.ColorPickerPopUp
import com.feraxhp.ktheme.components.colorPicker.toHexString
import com.feraxhp.ktheme.components.colorPicker.ColorPicker
import com.feraxhp.ktheme.components.common.ExpressiveColorSwatch
import com.feraxhp.ktheme.components.common.ExpressiveOuterCorner
import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.LocalDynamicColorSupported
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.icons.theme.Palette
import com.feraxhp.ktheme.icons.ThemeIcons


val DefaultSeedPresets: List<Color> = listOf(
    Color(0xFF4C662B),
    Color(0xFF6750A4),
    Color(0xFF006494),
    Color(0xFF006B5E),
    Color(0xFFB3261E),
    Color(0xFF984061),
    Color(0xFF8C5000),
    Color(0xFF3F51B5),
)

/**
 * Compact icon button that opens the full HSV color picker for the theme seed color.
 */
@Composable
fun SeedColorPicker(
    modifier: Modifier = Modifier,
    settings: DynamicThemeSettings = LocalThemeSettings.current,
) {
    val dynamic by settings.useDynamicColor.collectAsState()

    ColorPicker(
        modifier = modifier,
        initialColor = MaterialTheme.colorScheme.primary,
        onColorChange = { color ->
            if (dynamic) settings.setUseDynamicColor(false)
            settings.setSeedColor(color)
        },
    )
}

/**
 * Expressive seed-color selector combining curated tonal swatches, a live hex pill,
 * and a custom HSV color picker dialog.
 */
@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SeedColorSelector(
    modifier: Modifier = Modifier,
    presets: List<Color> = DefaultSeedPresets,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val seedColor by settings.seedColor.collectAsState()
    val useDynamicColor by settings.useDynamicColor.collectAsState()
    val dynamicActive = useDynamicColor && LocalDynamicColorSupported.current
    val controller = rememberColorPickerController()
    var openCustomPicker by remember { mutableStateOf(false) }

    val selectSeed: (Color) -> Unit = { color ->
        if (useDynamicColor) settings.setUseDynamicColor(false)
        settings.setSeedColor(color)
    }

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
                        text = strings.seedColorTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = strings.seedColorSubtitle,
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
                        text = if (dynamicActive) strings.dynamicColorTitle else seedColor.toHexString(),
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = if (dynamicActive) FontFamily.Default else FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                presets.forEach { preset ->
                    val isSelected = !dynamicActive && (preset.toArgb() == seedColor.toArgb())
                    ExpressiveColorSwatch(
                        color = preset,
                        selected = isSelected,
                        onClick = { selectSeed(preset) },
                    )
                }

                FilledTonalButton(
                    onClick = { openCustomPicker = true },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.height(42.dp),
                ) {
                    Icon(
                        imageVector = ThemeIcons.Palette,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(strings.customColorLabel)
                }
            }
        }
    }

    ColorPickerPopUp(
        openDialog = openCustomPicker,
        onDismissRequest = { openCustomPicker = false },
        initialColor = if (dynamicActive) MaterialTheme.colorScheme.primary else seedColor,
        onColorChange = selectSeed,
        controller = controller,
        title = strings.seedColorTitle,
        confirmLabel = strings.closeAction,
    )
}
