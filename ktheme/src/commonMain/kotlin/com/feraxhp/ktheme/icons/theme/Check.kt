package com.feraxhp.ktheme.icons.theme

import androidx.compose.ui.graphics.PathFillType.Companion.NonZero
import androidx.compose.ui.graphics.StrokeJoin.Companion.Round
import androidx.compose.ui.graphics.StrokeCap.Companion.Round as CapRound
import androidx.compose.ui.graphics.vector.ImageVector.Builder
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

import com.feraxhp.ktheme.icons.ThemeIcons


public val ThemeIcons.Check: ImageVector
    get() {
        if (_check != null) return _check!!
        _check = Builder(
            name = "Check",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color.Transparent),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2.5f,
                strokeLineCap = CapRound,
                strokeLineJoin = Round,
                pathFillType = NonZero,
            ) {
                moveTo(20f, 6f)
                lineTo(9f, 17f)
                lineToRelative(-5f, -5f)
            }
        }.build()
        return _check!!
    }

private var _check: ImageVector? = null
