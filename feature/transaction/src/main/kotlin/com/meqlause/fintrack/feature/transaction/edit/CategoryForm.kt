package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.domain.category.CategoryError

internal data class CategoryForm(
    val name: String = "",
    val iconKey: String = "other",
    val colorKey: String = "gray",
    val errors: Set<CategoryError> = emptySet(),
)
