package com.meqlause.fintrack.core.ui.picker

data class DayMark(
    val label: String,
    val isToday: Boolean = false,
    val isPicked: Boolean = false,
    val isRanged: Boolean = false,
    val isDisabled: Boolean = false,
    val isSunday: Boolean = false,
)
