package com.meqlause.fintrack.feature.credit.instalment

import com.meqlause.fintrack.core.model.Money
import java.time.YearMonth

internal data class InstalmentPortionRow(
    val number: Int,
    val statementMonth: YearMonth,
    val amount: Money,
    val billed: Boolean,
)
