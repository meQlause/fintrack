package com.meqlause.fintrack.core.designsystem.theme

import androidx.compose.ui.unit.Dp

object FintrackCalendarSizes {
    val monthTile: Dp = Dp(value = 50f)
    val dayCell: Dp = Dp(value = 44f)
    val ringWidth: Dp = Dp(value = 1.5f)
    val dotGap: Dp = Dp(value = 2f)
    val chevronTarget: Dp = Dp(value = 36f)
    val disabledAlpha: Float = tokenAlpha(value = 0.35f)

    private fun tokenAlpha(value: Float): Float = value
}
