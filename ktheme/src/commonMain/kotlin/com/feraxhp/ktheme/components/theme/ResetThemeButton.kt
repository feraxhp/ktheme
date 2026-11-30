package com.feraxhp.ktheme.components.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.feraxhp.ktheme.components.common.ExpressiveOuterCorner
import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.icons.theme.RotateCcw
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.icons.ThemeIcons


/**
 * Expressive tonal action button that restores every theme setting back to its default value.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ResetThemeButton(
    modifier: Modifier = Modifier,
    onReset: () -> Unit = {},
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    FilledTonalButton(
        onClick = { settings.resetToDefaults(onComplete = onReset) },
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(ExpressiveOuterCorner),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f),
            contentColor = MaterialTheme.colorScheme.onErrorContainer,
        ),
    ) {
        Icon(
            imageVector = ThemeIcons.RotateCcw,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
        )
        Spacer(Modifier.width(8.dp))
        Text(strings.resetAllTitle)
    }
}
