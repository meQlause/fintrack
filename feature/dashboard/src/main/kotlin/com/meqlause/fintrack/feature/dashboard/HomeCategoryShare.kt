package com.meqlause.fintrack.feature.dashboard

import com.meqlause.fintrack.core.model.Money

internal data class HomeCategoryShare(
    val name: String?,
    val amount: Money,
    val count: Int,
    val colorKey: String = "gray",
)
