package com.meqlause.fintrack.feature.credit.instalment

import com.meqlause.fintrack.core.model.Money
import java.time.YearMonth

internal data class InstalmentRow(
    val plan: InstalmentPlanInfo,
    val progress: InstalmentProgress,
    val sums: InstalmentAmounts,
    val portions: List<InstalmentPortionRow>,
) {
    val planId: Long get() = plan.planId
    val title: String get() = plan.title
    val cardName: String get() = plan.cardName
    val tenor: Int get() = progress.tenor
    val billed: Int get() = progress.billed
    val nextMonth: YearMonth? get() = progress.nextMonth
    val payoffMonth: YearMonth? get() = progress.payoffMonth
    val monthly: Money get() = sums.monthly
    val remaining: Money get() = sums.remaining

    val isFinished: Boolean
        get() = remaining.isZero

    val canPayOff: Boolean
        get() = !isFinished && payoffMonth == null
}

internal data class InstalmentPlanInfo(
    val planId: Long,
    val title: String,
    val cardName: String,
)

internal data class InstalmentProgress(
    val tenor: Int,
    val billed: Int,
    val nextMonth: YearMonth?,
    val payoffMonth: YearMonth?,
)

internal data class InstalmentAmounts(
    val monthly: Money,
    val remaining: Money,
)
