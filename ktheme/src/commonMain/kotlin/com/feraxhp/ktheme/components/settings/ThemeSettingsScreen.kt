package com.feraxhp.ktheme.components.settings

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp

import com.feraxhp.ktheme.components.theme.ContrastLevelSelector
import com.feraxhp.ktheme.components.theme.ColorOverridesSection
import com.feraxhp.ktheme.components.theme.ThemeAnimationToggle
import com.feraxhp.ktheme.components.theme.PaletteStyleSelector
import com.feraxhp.ktheme.components.theme.DynamicColorToggle
import com.feraxhp.ktheme.components.theme.ColorSpecSelector
import com.feraxhp.ktheme.components.theme.SeedColorSelector
import com.feraxhp.ktheme.components.theme.PlatformSelector
import com.feraxhp.ktheme.components.theme.ResetThemeButton
import com.feraxhp.ktheme.components.theme.ThemeSelector
import com.feraxhp.ktheme.components.theme.AmoledToggle
import com.feraxhp.ktheme.components.common.expressiveGroupItemShape
import com.feraxhp.ktheme.components.common.ExpressiveSettingGroup
import com.feraxhp.ktheme.components.common.ExpressiveOuterCorner
import com.feraxhp.ktheme.settings.LocalThemeSettingsStrings
import com.feraxhp.ktheme.settings.ThemeSettingsStrings
import com.feraxhp.ktheme.DynamicThemeSettings
import com.feraxhp.ktheme.LocalThemeSettings
import com.feraxhp.ktheme.icons.theme.ArrowBack
import com.feraxhp.ktheme.icons.ThemeIcons


/**
 * Dedicated Material 3 Expressive screen containing controls for every setting in [DynamicThemeSettings].
 *
 * Keeps [ThemePreviewCard] pinned at the top while only the configuration list scrolls vertically.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThemeSettingsScreen(
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    showPreview: Boolean = true,
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                scrollBehavior = scrollBehavior,
                navigationIcon = {
                    if (onBack != null) {
                        FilledTonalIconButton(
                            onClick = onBack,
                            modifier = Modifier.padding(start = 8.dp),
                        ) {
                            Icon(
                                imageVector = ThemeIcons.ArrowBack,
                                contentDescription = strings.backAction,
                            )
                        }
                    }
                },
                title = {
                    Column {
                        Text(
                            text = strings.screenTitle,
                            style = MaterialTheme.typography.titleLarge,
                        )
                        Text(
                            text = strings.screenSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        ThemeSettingsContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            showPreview = showPreview,
            settings = settings,
            strings = strings,
        )
    }
}

/**
 * Settings body with a static [ThemePreviewCard] header and independently scrolling configuration groups.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ThemeSettingsContent(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    showPreview: Boolean = true,
    settings: DynamicThemeSettings = LocalThemeSettings.current,
    strings: ThemeSettingsStrings = LocalThemeSettingsStrings.current,
) {
    val scrollState = rememberScrollState()
    val isScrolled by remember { derivedStateOf { scrollState.value > 0 } }
    val dividerAlpha by animateFloatAsState(
        targetValue = if (isScrolled) 1f else 0f,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
    )

    BoxWithConstraints(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter,
    ) {
        val pinPreview = showPreview && maxHeight >= 420.dp

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (pinPreview) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(top = 8.dp),
                ) {
                    ThemePreviewCard(
                        settings = settings,
                        strings = strings,
                    )
                    Spacer(Modifier.height(10.dp))
                    HorizontalDivider(
                        modifier = Modifier.alpha(dividerAlpha),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                    )
                }
            }

            Column(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .weight(1f, fill = false)
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(contentPadding),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                if (showPreview && !pinPreview) {
                    ThemePreviewCard(
                        settings = settings,
                        strings = strings,
                    )
                }

                ExpressiveSettingGroup(title = strings.sectionAppearance) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = expressiveGroupItemShape(0, 4),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = strings.themeModeTitle,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(Modifier.height(10.dp))
                            ThemeSelector(
                                modifier = Modifier.fillMaxWidth(),
                                settings = settings,
                                strings = strings,
                            )
                        }
                    }
                    DynamicColorToggle(
                        shape = expressiveGroupItemShape(1, 4),
                        settings = settings,
                        strings = strings,
                    )
                    AmoledToggle(
                        shape = expressiveGroupItemShape(2, 4),
                        settings = settings,
                        strings = strings,
                    )
                    ThemeAnimationToggle(
                        shape = expressiveGroupItemShape(3, 4),
                        settings = settings,
                        strings = strings,
                    )
                }

                ExpressiveSettingGroup(title = strings.sectionColors) {
                    SeedColorSelector(
                        shape = RoundedCornerShape(ExpressiveOuterCorner),
                        settings = settings,
                        strings = strings,
                    )
                    Spacer(Modifier.height(4.dp))
                    ColorOverridesSection(
                        settings = settings,
                        strings = strings,
                    )
                }

                ExpressiveSettingGroup(title = strings.sectionExpressive) {
                    PaletteStyleSelector(
                        shape = expressiveGroupItemShape(0, 4),
                        settings = settings,
                        strings = strings,
                    )
                    ContrastLevelSelector(
                        shape = expressiveGroupItemShape(1, 4),
                        settings = settings,
                        strings = strings,
                    )
                    ColorSpecSelector(
                        shape = expressiveGroupItemShape(2, 4),
                        settings = settings,
                        strings = strings,
                    )
                    PlatformSelector(
                        shape = expressiveGroupItemShape(3, 4),
                        settings = settings,
                        strings = strings,
                    )
                }

                ResetThemeButton(
                    settings = settings,
                    strings = strings,
                )

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}
