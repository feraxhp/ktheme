package com.feraxhp.ktheme.icons

import androidx.compose.ui.graphics.vector.ImageVector

import com.feraxhp.ktheme.icons.theme.ChevronRight
import com.feraxhp.ktheme.icons.theme.ArrowBack
import com.feraxhp.ktheme.icons.theme.RotateCcw
import com.feraxhp.ktheme.icons.theme.Contrast
import com.feraxhp.ktheme.icons.theme.Sparkles
import com.feraxhp.ktheme.icons.theme.Palette
import com.feraxhp.ktheme.icons.theme.Sliders
import com.feraxhp.ktheme.icons.theme.Github
import com.feraxhp.ktheme.icons.theme.Motion
import com.feraxhp.ktheme.icons.theme.Check
import com.feraxhp.ktheme.icons.theme.Close
import com.feraxhp.ktheme.icons.theme.Moon
import com.feraxhp.ktheme.icons.theme.Cpu
import com.feraxhp.ktheme.icons.theme.Sun


public object ThemeIcons

private var all: List<ImageVector>? = null

public val ThemeIcons.getAll: List<ImageVector>
    get() {
        if (all == null) {
            all = listOf(
                ChevronRight,
                ArrowBack,
                RotateCcw,
                Contrast,
                Sparkles,
                Palette,
                Sliders,
                Github,
                Motion,
                Check,
                Close,
                Moon,
                Cpu,
                Sun,
            )
        }
        return all!!
    }
