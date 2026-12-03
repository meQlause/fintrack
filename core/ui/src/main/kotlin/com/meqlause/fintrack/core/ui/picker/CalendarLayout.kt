package com.meqlause.fintrack.core.ui.picker

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

private val INDONESIAN: Locale = Locale.forLanguageTag("id")
private val MONTH_TITLE: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM yyyy", INDONESIAN)

internal fun monthSlots(month: YearMonth): List<LocalDate?> {
    val leading = month.atDay(1).dayOfWeek.value - 1
    return List(leading) { null } + (1..month.lengthOfMonth()).map { month.atDay(it) }
}

internal fun monthTitle(month: YearMonth): String = month.format(MONTH_TITLE).replaceFirstChar { it.uppercase() }

internal fun weekdayName(
    month: YearMonth,
    dayNumber: Int,
): String = month.atDay(dayNumber).dayOfWeek.getDisplayName(TextStyle.FULL, INDONESIAN)

internal fun LocalDate.isSunday(): Boolean = dayOfWeek == DayOfWeek.SUNDAY
