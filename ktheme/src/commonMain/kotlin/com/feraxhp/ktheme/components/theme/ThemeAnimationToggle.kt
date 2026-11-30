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
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.icons.theme.Motion
import com.feraxhp.ktheme.icons.theme.Check
import com.feraxhp.ktheme.icons.ThemeIcons


/**
 * Expressive switch row enabling or disabling animated color transitions on theme changes.
 */
@Composable
fun ThemeAnimationToggle(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val hasAnimation by settings.hasAnimation.collectAsState()

    ExpressiveSettingRow(
        modifier = modifier,
        title = strings.animationTitle,
        subtitle = strings.animationSubtitle,
        icon = ThemeIcons.Motion,
        active = hasAnimation,
        shape = shape,
        onClick = { settings.setHasAnimation(!hasAnimation) },
        trailing = {
            Switch(
                checked = hasAnimation,
                onCheckedChange = { settings.setHasAnimation(it) },
                thumbContent = if (hasAnimation) {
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
