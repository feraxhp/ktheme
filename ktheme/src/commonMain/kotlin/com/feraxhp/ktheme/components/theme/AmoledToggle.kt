package com.feraxhp.ktheme.components.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.size
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Icon
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

import com.feraxhp.ktheme.components.common.ExpressiveOuterCorner
import com.feraxhp.ktheme.components.common.ExpressiveSettingRow
import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.icons.theme.Contrast
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.icons.theme.Check
import com.feraxhp.ktheme.icons.ThemeIcons


/**
 * Expressive switch row toggling pure black AMOLED backgrounds in dark mode.
 */
@Composable
fun AmoledToggle(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val useAmoled by settings.useAmoled.collectAsState()

    ExpressiveSettingRow(
        modifier = modifier,
        title = strings.amoledTitle,
        subtitle = strings.amoledSubtitle,
        icon = ThemeIcons.Contrast,
        active = useAmoled,
        shape = shape,
        onClick = { settings.setUseAmoled(!useAmoled) },
        trailing = {
            Switch(
                checked = useAmoled,
                onCheckedChange = { settings.setUseAmoled(it) },
                thumbContent = if (useAmoled) {
                    {
                        Icon(
                            imageVector = ThemeIcons.Check,
                            contentDescription = null,
                            modifier = Modifier.size(SwitchDefaults.IconSize),
                        )
                    }
                } else {
                    null
                },
            )
        },
    )
}
