package com.meqlause.fintrack.feature.category

import com.meqlause.fintrack.core.model.Category

internal data class CategoryListCallbacks(
    val onEdit: (Category) -> Unit = {},
    val onMoveUp: (Category) -> Unit = {},
    val onMoveDown: (Category) -> Unit = {},
    val onSetArchived: (Category, Boolean) -> Unit = { _, _ -> },
    val onDelete: (Category) -> Unit = {},
)
