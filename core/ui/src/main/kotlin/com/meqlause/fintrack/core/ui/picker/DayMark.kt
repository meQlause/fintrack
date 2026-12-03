package com.meqlause.fintrack.core.ui.picker

// DOC-08: what one calendar cell shows; picked is the dark fill, ranged the lighter fill between two picked days
data class DayMark(
    val label: String,
    val isToday: Boolean = false,
    val isPicked: Boolean = false,
    val isRanged: Boolean = false,
    val isDisabled: Boolean = false,
)
