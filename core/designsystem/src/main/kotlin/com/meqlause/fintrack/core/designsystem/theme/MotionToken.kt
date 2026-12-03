package com.meqlause.fintrack.core.designsystem.theme

import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Immutable

@Immutable
data class MotionToken(
    val durationMillis: Int,
    val easing: Easing,
)

internal fun <T> MotionToken.toSpec(): FiniteAnimationSpec<T> = tween(durationMillis = durationMillis, easing = easing)
