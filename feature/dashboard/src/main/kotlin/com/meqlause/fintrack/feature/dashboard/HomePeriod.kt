package com.meqlause.fintrack.feature.dashboard

import com.meqlause.fintrack.core.model.Money
import java.time.LocalDate

internal data class HomePeriod(
    val startDate: LocalDate,
    val endDate: LocalDate,
    val income: Money,
    val expense: Money,
) {
    val netTotal: Money
        get() = income - expense
}
