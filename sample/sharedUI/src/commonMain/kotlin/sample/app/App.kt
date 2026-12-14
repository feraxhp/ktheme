package sample.app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.togetherWith
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.navigationevent.compose.rememberNavigationEventState
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.NavigationEventTransitionState
import androidx.navigationevent.NavigationEventInfo

import com.feraxhp.ktheme.components.settings.ThemeSettingsScreen
import com.feraxhp.ktheme.components.settings.ThemeSettingsButton
import com.feraxhp.ktheme.components.settings.ThemeSettingsTile
import com.feraxhp.ktheme.components.settings.ThemePreviewCard
import com.feraxhp.ktheme.components.common.ExpressiveSettingGroup
import com.feraxhp.ktheme.components.common.ExpressiveSettingRow
import com.feraxhp.ktheme.components.theme.SeedColorPicker
import com.feraxhp.ktheme.components.theme.ThemeSelector
import com.feraxhp.ktheme.colors.LocalSemanticColors
import com.feraxhp.ktheme.colors.ColorRole
import com.feraxhp.ktheme.icons.theme.ChevronRight
import com.feraxhp.ktheme.icons.theme.Sliders
import com.feraxhp.ktheme.icons.ThemeIcons
import com.feraxhp.ktheme.DynamicTheme


private sealed class SampleDestination : NavigationEventInfo() {
    data object Home : SampleDestination()
    data object Settings : SampleDestination()
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun App() = DynamicTheme {
    val backStack = remember { mutableStateListOf<SampleDestination>(SampleDestination.Home) }
    val currentDestination = backStack.last()

    fun navigateTo(destination: SampleDestination) {
        if (backStack.lastOrNull() != destination) backStack.add(destination)
    }

    fun popBack() {
        if (backStack.size > 1) backStack.removeAt(backStack.lastIndex)
    }

    val navState = rememberNavigationEventState(
        currentInfo = currentDestination,
        backInfo = backStack.dropLast(1).asReversed(),
    )

    NavigationBackHandler(
        state = navState,
        isBackEnabled = backStack.size > 1,
        onBackCompleted = { popBack() },
    )

    val backProgress = when (val transition = navState.transitionState) {
        is NavigationEventTransitionState.InProgress -> transition.latestEvent.progress
        is NavigationEventTransitionState.Idle       -> 0f
    }

    AnimatedContent(
        targetState = currentDestination,
        transitionSpec = {
            if (targetState == SampleDestination.Settings) {
                (slideInHorizontally { it / 4 } + fadeIn()) togetherWith
                    (slideOutHorizontally { -it / 6 } + fadeOut())
            } else {
                (slideInHorizontally { -it / 4 } + fadeIn()) togetherWith
                    (slideOutHorizontally { it / 4 } + fadeOut())
            }
        },
    ) { destination ->
        when (destination) {
            SampleDestination.Home -> SampleHomeScreen(
                onOpenFullSettings = { navigateTo(SampleDestination.Settings) },
            )

            SampleDestination.Settings -> ThemeSettingsScreen(
                onBack = { popBack() },
                modifier = Modifier.graphicsLayer {
                    val scale = 1f - (backProgress * 0.06f)
                    scaleX = scale
                    scaleY = scale
                    translationX = backProgress * 36f
                },
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SampleHomeScreen(
    onOpenFullSettings: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "KTheme",
                            style = MaterialTheme.typography.titleLarge,
                        )
                        Text(
                            text = "Material 3 Expressive showcase",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                },
                actions = {
                    ThemeSettingsButton(
                        modifier = Modifier.padding(end = 8.dp),
                    )
                },
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 620.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                ThemePreviewCard()

                ExpressiveSettingGroup(
                    title = "Quick Controls",
                    subtitle = "Drop-in standalone components",
                ) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            ThemeSelector(modifier = Modifier.weight(1f))
                            SeedColorPicker()
                        }
                    }
                }

                ExpressiveSettingGroup(
                    title = "Settings Entry Points",
                    subtitle = "Built-in bottom sheet or custom backstack navigation",
                ) {
                    ThemeSettingsTile()

                    Spacer(Modifier.height(4.dp))

                    ExpressiveSettingRow(
                        title = "Dedicated Settings Screen",
                        subtitle = "Navigate with backstack & predictive back",
                        icon = ThemeIcons.Sliders,
                        onClick = onOpenFullSettings,
                        trailing = {
                            Icon(
                                imageVector = ThemeIcons.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        },
                    )
                }

                ExpressiveSettingGroup(
                    title = "Harmonized Semantic Roles",
                    subtitle = "Automatically blended with the active seed color",
                ) {
                    val semantic = LocalSemanticColors.current
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        SemanticPill(
                            label = "Success",
                            role = semantic.success,
                            modifier = Modifier.weight(1f),
                        )
                        SemanticPill(
                            label = "Warning",
                            role = semantic.warning,
                            modifier = Modifier.weight(1f),
                        )
                        SemanticPill(
                            label = "Info",
                            role = semantic.info,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun SemanticPill(
    label: String,
    role: ColorRole,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = role.container,
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = role.onContainer,
            )
        }
    }
}
