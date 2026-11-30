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
import androidx.compose.animation.AnimatedContent
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.feraxhp.ktheme.components.settings.ThemeSettingsScreen
import com.feraxhp.ktheme.components.settings.ThemeSettingsButton
import com.feraxhp.ktheme.components.settings.ThemeSettingsTile
import com.feraxhp.ktheme.components.settings.ThemePreviewCard
import com.feraxhp.ktheme.components.theme.SeedColorPicker
import com.feraxhp.ktheme.components.theme.ThemeSelector
import com.feraxhp.ktheme.DynamicTheme


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun App() = DynamicTheme {
    var showSettingsScreen by remember { mutableStateOf(false) }

    AnimatedContent(targetState = showSettingsScreen) { inSettings ->
        if (inSettings) {
            ThemeSettingsScreen(
                onBack = { showSettingsScreen = false },
            )
        } else {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("KTheme Sample") },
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
                            .widthIn(max = 600.dp)
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        ThemePreviewCard()

                        Text(
                            text = "Quick Controls",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            ThemeSelector(modifier = Modifier.weight(1f))
                            SeedColorPicker()
                        }

                        Text(
                            text = "Access Components",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )

                        ThemeSettingsTile()

                        FilledTonalButton(
                            onClick = { showSettingsScreen = true },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                        ) {
                            Text("Open Dedicated Settings Screen")
                        }

                        Spacer(Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}
