package com.feraxhp.ktheme.components.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.feraxhp.ktheme.components.common.ExpressiveOuterCorner
import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.PaletteStyles
import com.feraxhp.ktheme.settings.Spec


/**
 * Expressive connected button group for choosing the Material [Spec] algorithm version.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ColorSpecSelector(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val activeSpec by settings.colorSpec.collectAsState()
    val activeStyle by settings.style.collectAsState()
    val cmfActive = activeStyle == PaletteStyles.Cmf
    val specs = listOf(Spec.Default, Spec.SPEC_2021, Spec.SPEC_2025, Spec.SPEC_2026)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = strings.colorSpecTitle,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = if (cmfActive) strings.colorSpecCmfNote else strings.colorSpecSubtitle,
                style = MaterialTheme.typography.bodySmall,
                color = if (cmfActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
            ) {
                specs.forEachIndexed { index, spec ->
                    val buttonShapes = when (index) {
                        0               -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                        specs.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                        else            -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                    }
                    val checked = if (cmfActive) spec == Spec.SPEC_2026 else spec == activeSpec

                    ToggleButton(
                        checked = checked,
                        enabled = !cmfActive,
                        onCheckedChange = { if (it) settings.setColorSpec(spec) },
                        shapes = buttonShapes,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(
                            text = strings.specLabel(spec),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}
