package com.meqlause.fintrack.feature.category

import com.meqlause.fintrack.core.model.Category
import com.meqlause.fintrack.core.model.CategoryKind

internal sealed interface CategoryUiState {
    data object Loading : CategoryUiState

    data class Empty(
        val kind: CategoryKind,
        val editor: CategoryEditor?,
    ) : CategoryUiState

    data class Success(
        val kind: CategoryKind,
        val categories: List<Category>,
        val editor: CategoryEditor?,
        val archiveOffer: Category?,
    ) : CategoryUiState
}
