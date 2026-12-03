package com.meqlause.fintrack.feature.category

import com.meqlause.fintrack.core.model.CategoryKind

internal data class CategoryCallbacks(
    val onBack: () -> Unit = {},
    val onSelectKind: (CategoryKind) -> Unit = {},
    val onAdd: () -> Unit = {},
    val list: CategoryListCallbacks = CategoryListCallbacks(),
    val editor: CategoryEditorCallbacks = CategoryEditorCallbacks(),
    val archiveOffer: ArchiveOfferCallbacks = ArchiveOfferCallbacks(),
)
