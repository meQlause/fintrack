package com.meqlause.fintrack.core.designsystem.theme

import androidx.compose.runtime.Immutable

@Immutable
class FintrackAlphas {
    val categoryTintLight: Float = tokenAlpha(value = 0.10f)
    val categoryTintDark: Float = tokenAlpha(value = 0.16f)
    val scrim: Float = tokenAlpha(value = 0.4f)

    private fun tokenAlpha(value: Float): Float = value
}
