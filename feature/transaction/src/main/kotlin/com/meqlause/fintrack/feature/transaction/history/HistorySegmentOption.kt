package com.meqlause.fintrack.feature.transaction.history

import androidx.compose.ui.graphics.Color

internal data class HistorySegmentOption<T>(
    val value: T,
    val label: String,
    val iconRes: Int? = null,
    val activeColor: Color = Color.Unspecified,
)
