package com.meqlause.fintrack.feature.category

import com.meqlause.fintrack.core.model.Category
import com.meqlause.fintrack.core.model.CategoryId
import com.meqlause.fintrack.core.model.CategoryKind

internal data class CategoryEditor(
    val categoryId: CategoryId?,
    val kind: CategoryKind,
    val name: String,
    val iconKey: String,
    val colorKey: String,
) {
    companion object {
        fun forNew(kind: CategoryKind): CategoryEditor =
            CategoryEditor(
                categoryId = null,
                kind = kind,
                name = "",
                iconKey = CategoryAppearance.DEFAULT_ICON,
                colorKey = CategoryAppearance.DEFAULT_COLOR,
            )

        fun draftOf(category: Category): CategoryEditor =
            CategoryEditor(
                categoryId = category.categoryId,
                kind = category.profile.kind,
                name = category.profile.name,
                iconKey = category.profile.appearance.iconKey,
                colorKey = category.profile.appearance.colorKey,
            )
    }
}
