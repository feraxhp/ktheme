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
import com.feraxhp.ktheme.LocalDynamicColorSupported
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.icons.theme.Sparkles
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.icons.theme.Check
import com.feraxhp.ktheme.icons.ThemeIcons


/**
 * Expressive switch row controlling system dynamic color (Android 12+ wallpaper extraction).
 */
@Composable
fun DynamicColorToggle(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val useDynamicColor by settings.useDynamicColor.collectAsState()
    val supported = LocalDynamicColorSupported.current
    val effectiveChecked = useDynamicColor && supported

    ExpressiveSettingRow(
        modifier = modifier,
        title = strings.dynamicColorTitle,
        subtitle = if (supported) strings.dynamicColorSubtitle else strings.dynamicColorUnsupported,
        icon = ThemeIcons.Sparkles,
        active = effectiveChecked,
        enabled = supported,
        shape = shape,
        onClick = { settings.setUseDynamicColor(!useDynamicColor) },
        trailing = {
            Switch(
                checked = effectiveChecked,
                onCheckedChange = { settings.setUseDynamicColor(it) },
                enabled = supported,
                thumbContent = if (effectiveChecked) {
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
