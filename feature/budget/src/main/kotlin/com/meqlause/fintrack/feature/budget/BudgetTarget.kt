package com.meqlause.fintrack.feature.budget

import com.meqlause.fintrack.core.model.CategoryId

internal data class BudgetTarget(
    val categoryId: CategoryId?,
    val categoryName: String?,
)
