package sample.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.feraxhp.ktheme.DynamicTheme
import com.feraxhp.ktheme.components.theme.SeedColorPicker
import com.feraxhp.ktheme.components.theme.ThemeSelector

@Composable
fun App() = DynamicTheme {
    Scaffold(
        topBar = {},
        content = { innerPadding ->

            Column(
                modifier = Modifier.padding(innerPadding)
            ) {

                //TopBar(Modifier.padding(top = localValues.calculateTopPadding()))

                Row(
                    Modifier
                        .padding(top = 24.dp)
                        .widthIn(Dp.Unspecified, 450.dp)
                        .align(Alignment.CenterHorizontally),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ThemeSelector(
                        Modifier
                            .weight(2f)
                            .padding(horizontal = 8.dp),
                    )

                    SeedColorPicker()
                }
            }
        }
    )
}