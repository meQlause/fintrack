package com.meqlause.fintrack.core.designsystem.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp

@Immutable
class FintrackShapes {
    val small: CornerBasedShape = RoundedCornerShape(size = Dp(value = 8f))
    val medium: CornerBasedShape = RoundedCornerShape(size = Dp(value = 16f))
    val large: CornerBasedShape = RoundedCornerShape(size = Dp(value = 24f))
    val sheet: Shape = RoundedCornerShape(topStart = Dp(value = 28f), topEnd = Dp(value = 28f))
    val full: Shape = CircleShape

    val categoryIcon: CornerBasedShape = RoundedCornerShape(size = Dp(value = 12f))

    val card: CornerBasedShape = RoundedCornerShape(size = Dp(value = 18f))
    val walletIcon: CornerBasedShape = RoundedCornerShape(size = Dp(value = 9f))
    val keypadKey: CornerBasedShape = RoundedCornerShape(size = Dp(value = 14f))
    val chip: CornerBasedShape = RoundedCornerShape(size = Dp(value = 6f))
    val segmentTrack: CornerBasedShape = RoundedCornerShape(size = Dp(value = 12f))
    val segmentPill: CornerBasedShape = RoundedCornerShape(size = Dp(value = 9f))
    val shortcutIcon: CornerBasedShape = RoundedCornerShape(size = Dp(value = 10f))
}
