package com.feraxhp.ktheme.components.theme

import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.feraxhp.ktheme.LocalThemeSettings
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.feraxhp.ktheme.icons.ThemeIcons
import com.feraxhp.ktheme.icons.theme.Cpu
import com.feraxhp.ktheme.icons.theme.Moon
import com.feraxhp.ktheme.icons.theme.Sun

@Composable
fun ThemeSelector(
    modifier: Modifier = Modifier,
    noLabels: Boolean = false
) {

    val dts = LocalThemeSettings.current
    val theme = dts.theme.collectAsState()

    SegmentedButton(
        modifier = Modifier
            .widthIn(Dp.Unspecified, 400.dp)
            .then(modifier)
        ,
        segments = listOf(
            Segment(text = if (noLabels) "" else "System", icon = ThemeIcons.Cpu, onClick = { dts.setTheme(null) }),
            Segment(text = if (noLabels) "" else "Dark", icon = ThemeIcons.Moon, onClick = { dts.setTheme(true) }),
            Segment(text = if (noLabels) "" else "Light", icon = ThemeIcons.Sun, onClick = { dts.setTheme(false) })
        ),
        selectedValue = when (theme.value) { null -> 0 true -> 1 false -> 2 },
    )
}

data class Segment(
    val text: String,
    val icon: ImageVector? = null,
    val enabled: Boolean = true,
    val onClick: () -> Unit = {}
)


@Composable
private fun SegmentedButton(
    modifier: Modifier = Modifier,
    segments: List<Segment> = listOf(
        Segment("Selected"),
        Segment("enable"),
        Segment("Disable", enabled = false),
        Segment("enable")
    ),
    space: Dp = SegmentedButtonDefaults.BorderWidth,
    selectedValue: Int = 0,
) {
    SingleChoiceSegmentedButtonRow(modifier, space) {
        segments.forEachIndexed { index, segment ->
            SegmentedButton(
                icon = { if (segment.icon !== null) Icon(imageVector = segment.icon, contentDescription = null) },
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = segments.size
                ),
                onClick = segment.onClick,
                selected = index == selectedValue,
                label = { Text(segment.text) }
            )
        }
    }
}