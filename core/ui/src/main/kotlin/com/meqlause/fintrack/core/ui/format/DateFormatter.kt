package com.meqlause.fintrack.core.ui.format

import java.time.Clock
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateFormatter {
    private const val TODAY_LABEL = "Hari ini"
    private const val YESTERDAY_LABEL = "Kemarin"
    private const val TIME_PATTERN = "HH:mm"
    private const val SUNDAY_INDEX = 7
    private val timeFormat = DateTimeFormatter.ofPattern(TIME_PATTERN, Locale.ROOT)
    private val weekdaysId = listOf("Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab")
    private val monthsId = listOf("Jan", "Feb", "Mar", "Apr", "Mei", "Jun", "Jul", "Agu", "Sep", "Okt", "Nov", "Des")

    fun dayLabel(
        date: LocalDate,
        clock: Clock,
    ): String {
        val today = LocalDate.now(clock)
        return when (date) {
            today -> TODAY_LABEL
            today.minusDays(1L) -> YESTERDAY_LABEL
            else -> "${weekdayShort(date)}, ${date.dayOfMonth} ${monthShort(date)}"
        }
    }

    fun timeLabel(time: LocalTime): String = time.format(timeFormat)

    private fun weekdayShort(date: LocalDate): String = weekdaysId[date.dayOfWeek.value % SUNDAY_INDEX]

    fun monthShort(date: LocalDate): String = monthsId[date.monthValue - 1]
}
