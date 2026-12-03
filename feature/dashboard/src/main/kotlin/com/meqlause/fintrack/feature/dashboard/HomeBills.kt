package com.meqlause.fintrack.feature.dashboard

import com.meqlause.fintrack.core.model.Money

internal data class HomeBills(
    val bills: List<HomeBill>,
    val instalmentsDue: Money,
)
