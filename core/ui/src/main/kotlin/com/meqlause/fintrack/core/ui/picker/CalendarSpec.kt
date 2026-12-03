package com.meqlause.fintrack.core.ui.picker

import java.time.LocalDate

data class CalendarSpec(
    val title: String,
    val today: LocalDate,
    val first: LocalDate?,
    val last: LocalDate? = first,
    val summary: String? = null,
    val canSave: Boolean = true,
)
