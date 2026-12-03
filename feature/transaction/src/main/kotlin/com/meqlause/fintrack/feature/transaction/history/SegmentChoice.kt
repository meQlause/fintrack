package com.meqlause.fintrack.feature.transaction.history

internal data class SegmentChoice<T>(
    val selected: T,
    val onPick: (T) -> Unit,
)
