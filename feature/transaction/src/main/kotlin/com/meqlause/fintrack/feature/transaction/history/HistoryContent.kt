package com.meqlause.fintrack.feature.transaction.history

internal data class HistoryContent(
    val groups: List<HistoryDayGroup>,
    val totals: HistoryTotals,
    val hasRecords: Boolean,
)
