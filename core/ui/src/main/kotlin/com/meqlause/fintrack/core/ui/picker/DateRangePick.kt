package com.meqlause.fintrack.core.ui.picker

import java.time.LocalDate

// FR-113, DOC-08: a start and end chosen on a calendar; the end is null while the second tap is still due
data class DateRangePick(
    val start: LocalDate,
    val finish: LocalDate? = null,
) {
    // a tap after the start closes the range; any other tap begins a new one
    fun tapped(date: LocalDate): DateRangePick =
        if (finish == null &&
            date >= start
        ) {
            copy(finish = date)
        } else {
            DateRangePick(date)
        }

    // the finished range, or null while the end is missing
    fun toRange(): ClosedRange<LocalDate>? = finish?.let { start..it }

    companion object {
        fun from(range: ClosedRange<LocalDate>): DateRangePick = DateRangePick(range.start, range.endInclusive)
    }
}
