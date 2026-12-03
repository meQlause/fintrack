package com.meqlause.fintrack.feature.budget

import com.meqlause.fintrack.core.domain.budget.BudgetStatus

internal data class BudgetRow(
    val target: BudgetTarget,
    val status: BudgetStatus,
)
