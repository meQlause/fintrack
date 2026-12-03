package com.meqlause.fintrack.feature.transaction.history

import com.meqlause.fintrack.core.domain.period.Period

internal data class HistoryQuery(
    val filter: HistoryFilter,
    val period: Period,
)
