package com.feraxhp.ktheme.components.settings

import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.ModalBottomSheet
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.feraxhp.ktheme.components.common.ExpressiveOuterCorner
import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.icons.theme.ChevronRight
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.LocalThemeIsDark
import com.feraxhp.ktheme.icons.theme.Palette
import com.feraxhp.ktheme.icons.theme.Sliders
import com.feraxhp.ktheme.icons.theme.Close
import com.feraxhp.ktheme.icons.ThemeIcons


/**
 * Expressive settings card tile showing active theme status and swatches.
 *
 * Opens an embedded Material 3 [ModalBottomSheet] with [ThemeSettingsContent] by default;
 * supply [onClick] to route to [ThemeSettingsScreen] via custom navigation instead.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ThemeSettingsTile(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    shape: RoundedCornerShape = RoundedCornerShape(ExpressiveOuterCorner),
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    var openSheet by remember { mutableStateOf(false) }

    val theme by settings.theme.collectAsState()
    val style by settings.style.collectAsState()
    val useAmoled by settings.useAmoled.collectAsState()
    val isDark by LocalThemeIsDark.current

    val modeText = when (theme) {
        null  -> strings.themeModeSystem
        true  -> if (useAmoled) "${strings.themeModeDark} • AMOLED" else strings.themeModeDark
        false -> strings.themeModeLight
    }
    val summary = "$modeText • ${strings.styleLabel(style)}"

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .clickable {
                if (onClick != null) onClick()
                else openSheet = true
            },
        shape = shape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = ThemeIcons.Palette,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(22.dp),
                )
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.openSettingsTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(Modifier.width(10.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy((-4).dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                listOf(
                    MaterialTheme.colorScheme.primary,
                    MaterialTheme.colorScheme.secondary,
                    if (isDark && useAmoled) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.tertiary,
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

            Icon(
                imageVector = ThemeIcons.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
        }
    }

    if (onClick == null && openSheet) {
        ThemeSettingsBottomSheet(
            onDismissRequest = { openSheet = false },
            settings = settings,
            strings = strings,
        )
    }
}

/**
 * Compact expressive trigger button (icon-only or extended tonal pill) for toolbars and app bars.
 *
 * Opens an embedded [ModalBottomSheet] by default when [onClick] is `null`.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ThemeSettingsButton(
    modifier: Modifier = Modifier,
    extended: Boolean = false,
    onClick: (() -> Unit)? = null,
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    var openSheet by remember { mutableStateOf(false) }
    val trigger = {
        if (onClick != null) onClick()
        else openSheet = true
    }

    if (extended) {
        FilledTonalButton(
            onClick = trigger,
            modifier = modifier,
            shape = RoundedCornerShape(18.dp),
        ) {
            Icon(
                imageVector = ThemeIcons.Sliders,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(8.dp))
            Text(strings.openSettingsTitle)
        }
    } else {
        FilledTonalIconButton(
            onClick = trigger,
            modifier = modifier,
        ) {
            Icon(
                imageVector = ThemeIcons.Sliders,
                contentDescription = strings.openSettingsTitle,
            )
        }
    }

    if (onClick == null && openSheet) {
        ThemeSettingsBottomSheet(
            onDismissRequest = { openSheet = false },
            settings = settings,
            strings = strings,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ThemeSettingsBottomSheet(
    onDismissRequest: () -> Unit,
    settings: DynamicThemeSettings,
    strings: ThemeSettingsStrings,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        containerColor = MaterialTheme.colorScheme.surface,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.screenTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = strings.screenSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                FilledTonalIconButton(onClick = onDismissRequest) {
                    Icon(
                        imageVector = ThemeIcons.Close,
                        contentDescription = strings.closeAction,
                    )
                }
            }

            ThemeSettingsContent(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                settings = settings,
                strings = strings,
            )
        }
    }
}
