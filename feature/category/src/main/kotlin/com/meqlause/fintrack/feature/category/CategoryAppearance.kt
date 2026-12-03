package com.meqlause.fintrack.feature.category

import com.meqlause.fintrack.core.designsystem.icon.FintrackIcons
import com.meqlause.fintrack.core.domain.category.DefaultCategory

internal object CategoryAppearance {
    const val DEFAULT_ICON = "other"
    const val DEFAULT_COLOR = "gray"

    val iconKeys: List<String> = FintrackIcons.categoryKeys
    val colorKeys: List<String> = DefaultCategory.entries.map { it.colorKey }.distinct()
}
