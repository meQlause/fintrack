package com.meqlause.fintrack.feature.transaction.history

import com.meqlause.fintrack.core.domain.period.Period
import com.meqlause.fintrack.core.domain.period.PeriodCalculator
import java.time.YearMonth

internal fun monthPeriod(
    month: YearMonth,
    startDay: Int,
): Period = PeriodCalculator.periodContaining(month.atDay(startDay), startDay)
