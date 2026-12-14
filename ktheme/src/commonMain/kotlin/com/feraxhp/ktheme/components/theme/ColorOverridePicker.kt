package com.feraxhp.ktheme.components.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.foundation.clickable
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Badge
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.animation.core.animateFloatAsState

import com.feraxhp.ktheme.components.common.expressiveGroupItemShape
import com.feraxhp.ktheme.components.common.ExpressiveOuterCorner
import com.feraxhp.ktheme.components.common.ExpressiveSettingRow
import com.feraxhp.ktheme.components.colorPicker.ColorPickerPopUp
import com.feraxhp.ktheme.components.colorPicker.toHexString
import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.icons.theme.ChevronRight
import com.feraxhp.ktheme.icons.theme.RotateCcw
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.icons.theme.Palette
import com.feraxhp.ktheme.icons.ThemeIcons


/**
 * Expressive picker row for an optional Material color-role override with one-tap auto reset.
 */
@Composable
fun ColorRoleOverrideRow(
    title: String,
    overrideColor: Color?,
    effectiveColor: Color,
    onColorChange: (Color?) -> Unit,
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    var openPicker by remember { mutableStateOf(false) }
    val isCustom = overrideColor != null
    val displayedColor = overrideColor ?: effectiveColor

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .clickable { openPicker = true },
        shape = shape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(displayedColor)
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant,
                        shape = RoundedCornerShape(12.dp),
                    ),
            )

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = if (isCustom) "${strings.overrideActiveLabel} • ${displayedColor.toHexString()}"
                           else "${strings.autoLabel} • ${displayedColor.toHexString()}",
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = FontFamily.Monospace,
                    color = if (isCustom) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            if (isCustom) {
                FilledTonalIconButton(
                    onClick = { onColorChange(null) },
                    modifier = Modifier.size(36.dp),
                ) {
                    Icon(
                        imageVector = ThemeIcons.RotateCcw,
                        contentDescription = strings.resetRoleAction,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }

    ColorPickerPopUp(
        openDialog = openPicker,
        onDismissRequest = { openPicker = false },
        initialColor = displayedColor,
        onColorChange = { onColorChange(it) },
        title = title,
        confirmLabel = strings.closeAction,
        showAlpha = false,
    )
}

@Composable
fun PrimaryColorPicker(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val primary by settings.primary.collectAsState()
    ColorRoleOverrideRow(
        title = strings.primaryColorTitle,
        overrideColor = primary,
        effectiveColor = MaterialTheme.colorScheme.primary,
        onColorChange = { settings.setPrimaryColor(it) },
        modifier = modifier,
        shape = shape,
        strings = strings,
    )
}

@Composable
fun SecondaryColorPicker(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val secondary by settings.secondary.collectAsState()
    ColorRoleOverrideRow(
        title = strings.secondaryColorTitle,
        overrideColor = secondary,
        effectiveColor = MaterialTheme.colorScheme.secondary,
        onColorChange = { settings.setSecondaryColor(it) },
        modifier = modifier,
        shape = shape,
        strings = strings,
    )
}

@Composable
fun TertiaryColorPicker(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val tertiary by settings.tertiary.collectAsState()
    ColorRoleOverrideRow(
        title = strings.tertiaryColorTitle,
        overrideColor = tertiary,
        effectiveColor = MaterialTheme.colorScheme.tertiary,
        onColorChange = { settings.setTertiaryColor(it) },
        modifier = modifier,
        shape = shape,
        strings = strings,
    )
}

@Composable
fun NeutralColorPicker(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val neutral by settings.neutral.collectAsState()
    ColorRoleOverrideRow(
        title = strings.neutralColorTitle,
        overrideColor = neutral,
        effectiveColor = MaterialTheme.colorScheme.surface,
        onColorChange = { settings.setNeutralColor(it) },
        modifier = modifier,
        shape = shape,
        strings = strings,
    )
}

@Composable
fun NeutralVariantColorPicker(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val neutralVariant by settings.neutralVariant.collectAsState()
    ColorRoleOverrideRow(
        title = strings.neutralVariantColorTitle,
        overrideColor = neutralVariant,
        effectiveColor = MaterialTheme.colorScheme.surfaceVariant,
        onColorChange = { settings.setNeutralVariantColor(it) },
        modifier = modifier,
        shape = shape,
        strings = strings,
    )
}

@Composable
fun ErrorColorPicker(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val error by settings.error.collectAsState()
    ColorRoleOverrideRow(
        title = strings.errorColorTitle,
        overrideColor = error,
        effectiveColor = MaterialTheme.colorScheme.error,
        onColorChange = { settings.setErrorColor(it) },
        modifier = modifier,
        shape = shape,
        strings = strings,
    )
}

/**
 * Collapsible expressive card grouping all 6 optional Material role color overrides.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ColorOverridesSection(
    modifier: Modifier = Modifier,
    initiallyExpanded: Boolean = false,
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    var expanded by remember { mutableStateOf(initiallyExpanded) }
    val primary by settings.primary.collectAsState()
    val secondary by settings.secondary.collectAsState()
    val tertiary by settings.tertiary.collectAsState()
    val neutral by settings.neutral.collectAsState()
    val neutralVariant by settings.neutralVariant.collectAsState()
    val error by settings.error.collectAsState()

    val overrideCount = listOf(primary, secondary, tertiary, neutral, neutralVariant, error).count { it != null }
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 90f else 0f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        ExpressiveSettingRow(
            title = strings.overridesTitle,
            subtitle = strings.overridesSubtitle,
            icon = ThemeIcons.Palette,
            active = expanded || overrideCount > 0,
            shape = if (expanded) expressiveGroupItemShape(0, 7) else RoundedCornerShape(ExpressiveOuterCorner),
            onClick = { expanded = !expanded },
            trailing = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (overrideCount > 0) {
                        Badge(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                        ) {
                            Text("$overrideCount")
                        }
                    }
                    Icon(
                        imageVector = ThemeIcons.ChevronRight,
                        contentDescription = null,
                        modifier = Modifier.rotate(chevronRotation),
                    )
                }
            },
        )

        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically(MaterialTheme.motionScheme.defaultSpatialSpec()) + fadeIn(),
            exit = shrinkVertically(MaterialTheme.motionScheme.defaultSpatialSpec()) + fadeOut(),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                PrimaryColorPicker(shape = expressiveGroupItemShape(1, 7), settings = settings, strings = strings)
                SecondaryColorPicker(shape = expressiveGroupItemShape(2, 7), settings = settings, strings = strings)
                TertiaryColorPicker(shape = expressiveGroupItemShape(3, 7), settings = settings, strings = strings)
                NeutralColorPicker(shape = expressiveGroupItemShape(4, 7), settings = settings, strings = strings)
                NeutralVariantColorPicker(shape = expressiveGroupItemShape(5, 7), settings = settings, strings = strings)
                ErrorColorPicker(shape = expressiveGroupItemShape(6, 7), settings = settings, strings = strings)
            }
        }
    }
}
