package com.feraxhp.ktheme.components.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp

import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.icons.ThemeIcons
import com.feraxhp.ktheme.icons.theme.Moon
import com.feraxhp.ktheme.icons.theme.Cpu
import com.feraxhp.ktheme.icons.theme.Sun


/**
 * Material 3 Expressive connected button group for switching between System, Dark, and Light themes.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ThemeSelector(
    modifier: Modifier = Modifier,
    noLabels: Boolean = false,
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val theme by settings.theme.collectAsState()
    val selectedIndex = when (theme) {
        null  -> 0
        true  -> 1
        false -> 2
    }

    val segments = listOf(
        Segment(
            text = if (noLabels) "" else strings.themeModeSystem,
            icon = ThemeIcons.Cpu,
            onClick = { settings.setTheme(null) },
        ),
        Segment(
            text = if (noLabels) "" else strings.themeModeDark,
            icon = ThemeIcons.Moon,
            onClick = { settings.setTheme(true) },
        ),
        Segment(
            text = if (noLabels) "" else strings.themeModeLight,
            icon = ThemeIcons.Sun,
            onClick = { settings.setTheme(false) },
        ),
    )

    Row(
        modifier = Modifier
            .widthIn(Dp.Unspecified, 420.dp)
            .then(modifier),
        horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
    ) {
        segments.forEachIndexed { index, segment ->
            val shapes = when (index) {
                0                 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                segments.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                else              -> ButtonGroupDefaults.connectedMiddleButtonShapes()
            }

            ToggleButton(
                checked = index == selectedIndex,
                onCheckedChange = { if (it) segment.onClick() },
                enabled = segment.enabled,
                shapes = shapes,
                contentPadding = if (noLabels) PaddingValues(horizontal = 12.dp, vertical = 8.dp) else ToggleButtonDefaults.ContentPadding,
                modifier = Modifier.weight(1f),
            ) {
                if (segment.icon != null) {
                    Icon(
                        imageVector = segment.icon,
                        contentDescription = segment.text.ifEmpty { null },
                        modifier = Modifier.size(ToggleButtonDefaults.IconSize),
                    )
                    if (segment.text.isNotEmpty()) {
                        Spacer(Modifier.width(ToggleButtonDefaults.IconSpacing))
                    }
                }
                if (segment.text.isNotEmpty()) {
                    Text(
                        text = segment.text,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

data class Segment(
    val text: String,
    val icon: ImageVector? = null,
    val enabled: Boolean = true,
    val onClick: () -> Unit = {},
)
