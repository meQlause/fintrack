package com.meqlause.fintrack.core.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.platform.LocalDensity

object LargeText {
    private const val SCALE = 1.5f

    val isOn: Boolean
        @Composable
        @ReadOnlyComposable
        get() = LocalDensity.current.fontScale >= SCALE
}
