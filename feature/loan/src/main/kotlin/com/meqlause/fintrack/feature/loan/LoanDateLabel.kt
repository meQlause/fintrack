package com.meqlause.fintrack.feature.loan

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val LOAN_DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.forLanguageTag("id"))

internal fun LocalDate.loanDateLabel(): String = format(LOAN_DATE)
