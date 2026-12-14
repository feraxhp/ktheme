package com.feraxhp.ktheme.components.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp

import com.materialkolor.material3.rememberDynamicColorScheme

import com.feraxhp.ktheme.components.common.ExpressiveInnerCorner
import com.feraxhp.ktheme.components.common.ExpressiveOuterCorner
import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.LocalDynamicColorSupported
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.LocalThemeIsDark
import com.feraxhp.ktheme.getColorScheme
import com.feraxhp.ktheme.PaletteStyles


/**
 * Expressive palette-style selector rendering a live 3-color preview cluster for each [PaletteStyles].
 *
 * When [PaletteStyles.Cmf] is active, expands an inline [CmfTertiarySeedPicker] to configure the
 * optional second seed color used by the 2026 CMF scheme.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun PaletteStyleSelector(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val activeStyle by settings.style.collectAsState()
    val seedColor by settings.seedColor.collectAsState()
    val cmfTertiarySeed by settings.cmfTertiarySeed.collectAsState()
    val useDynamicColor by settings.useDynamicColor.collectAsState()
    val colorSpec by settings.colorSpec.collectAsState()
    val platform by settings.platform.collectAsState()
    val isDark by LocalThemeIsDark.current

    val dynamicScheme = if (useDynamicColor && LocalDynamicColorSupported.current) {
        getColorScheme(isDark)
    } else {
        null
    }
    val effectiveSeed = dynamicScheme?.primary ?: seedColor

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = strings.paletteStyleTitle,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = strings.paletteStyleSubtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(Modifier.height(14.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                PaletteStyles.entries.forEach { paletteStyle ->
                    val previewScheme = rememberDynamicColorScheme(
                        seedColor   = effectiveSeed,
                        isDark      = isDark,
                        style       = paletteStyle.toPaletteStyle(cmfTertiarySeed),
                        specVersion = colorSpec.spec,
                        platform    = platform.platform,
                    )
                    val checked = paletteStyle == activeStyle

                    ToggleButton(
                        checked = checked,
                        onCheckedChange = { if (it) settings.setStyle(paletteStyle) },
                        shapes = ToggleButtonDefaults.shapes(),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy((-4).dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            listOf(
                                previewScheme.primary,
                                previewScheme.secondary,
                                previewScheme.tertiary,
                            ).forEach { dotColor ->
                                Box(
                                    modifier = Modifier
                                        .size(12.dp)
                                        .clip(CircleShape)
                                        .background(dotColor),
                                )
                            }
                        }
                        Spacer(Modifier.width(8.dp))
                        Text(strings.styleLabel(paletteStyle))
                    }
                }
            }

            AnimatedVisibility(
                visible = activeStyle == PaletteStyles.Cmf,
                enter = expandVertically(MaterialTheme.motionScheme.defaultSpatialSpec()) + fadeIn(),
                exit = shrinkVertically(MaterialTheme.motionScheme.defaultSpatialSpec()) + fadeOut(),
            ) {
                Column(modifier = Modifier.padding(top = 14.dp)) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = strings.cmfTertiarySeedSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(8.dp))
                    CmfTertiarySeedPicker(
                        shape = RoundedCornerShape(ExpressiveInnerCorner * 2),
                        settings = settings,
                        strings = strings,
                    )
                }
            }
        }
    }
}

/**
 * Standalone picker row for the optional secondary seed color used by [PaletteStyles.Cmf].
 */
@Composable
fun CmfTertiarySeedPicker(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val cmfTertiarySeed by settings.cmfTertiarySeed.collectAsState()
    ColorRoleOverrideRow(
        title = strings.cmfTertiarySeedTitle,
        overrideColor = cmfTertiarySeed,
        effectiveColor = MaterialTheme.colorScheme.tertiary,
        onColorChange = { settings.setCmfTertiarySeed(it) },
        modifier = modifier,
        shape = shape,
        strings = strings,
    )
}
