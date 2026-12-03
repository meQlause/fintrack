package com.meqlause.fintrack.core.ui.picker

import java.time.LocalDate

// DOC-08: the title and what the calendar highlights; one picked date has first == last, a range shades between
data class CalendarSpec(
    val title: String,
    val today: LocalDate,
    val first: LocalDate?,
    val last: LocalDate? = first,
)
