package com.meqlause.fintrack.core.ui.picker

import java.time.LocalDate

data class DayGridSpec(
    val title: String,
    val selectedDay: Int?,
    val today: LocalDate,
)
