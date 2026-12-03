package com.meqlause.fintrack.feature.credit.instalment

import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

private val MONTH_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("MMM yyyy", Locale.forLanguageTag("id-ID"))

internal fun YearMonth.label(): String = format(MONTH_FORMAT)
