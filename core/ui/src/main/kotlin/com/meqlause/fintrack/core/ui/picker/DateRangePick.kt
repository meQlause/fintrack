package com.meqlause.fintrack.core.ui.picker

import java.time.LocalDate

data class DateRangePick(
    val start: LocalDate,
    val finish: LocalDate? = null,
) {
    fun tapped(date: LocalDate): DateRangePick =
        if (finish == null &&
            date >= start
        ) {
            copy(finish = date)
        } else {
            DateRangePick(date)
        }

    fun toRange(): ClosedRange<LocalDate>? = finish?.let { start..it }

    companion object {
        fun from(range: ClosedRange<LocalDate>): DateRangePick = DateRangePick(range.start, range.endInclusive)
    }
}
