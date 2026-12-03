package com.meqlause.fintrack.feature.budget

import com.meqlause.fintrack.core.model.Category

internal data class BudgetUiState(
    val loaded: Boolean = false,
    val overall: BudgetRow? = null,
    val rows: List<BudgetRow> = emptyList(),
    val categories: List<Category> = emptyList(),
    val editor: BudgetEditor? = null,
)
