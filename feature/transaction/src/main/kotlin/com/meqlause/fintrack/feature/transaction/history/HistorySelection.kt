package com.meqlause.fintrack.feature.transaction.history

import com.meqlause.fintrack.core.model.HistoryView
import com.meqlause.fintrack.core.model.TransactionType
import java.time.YearMonth

internal data class HistorySelection(
    val month: YearMonth,
    val filter: HistoryFilter = HistoryFilter(),
    val sheetState: HistorySheetState = HistorySheetState(pickerYear = month.year),
    val statsView: HistoryStatsView = HistoryStatsView(),
) {
    val isSearchOpen: Boolean get() = sheetState.isSearchOpen
    val sheet: HistorySheet? get() = sheetState.sheet
    val pickerYear: Int get() = sheetState.pickerYear
    val view: HistoryView get() = statsView.view
    val statisticsType: TransactionType get() = statsView.statisticsType
    val isCategoriesExpanded: Boolean get() = statsView.isCategoriesExpanded

    fun withSheet(change: HistorySheetState.() -> HistorySheetState): HistorySelection =
        copy(sheetState = sheetState.change())

    fun withStats(change: HistoryStatsView.() -> HistoryStatsView): HistorySelection =
        copy(statsView = statsView.change())
}

internal data class HistorySheetState(
    val isSearchOpen: Boolean = false,
    val sheet: HistorySheet? = null,
    val pickerYear: Int,
)

internal data class HistoryStatsView(
    val view: HistoryView = HistoryView.LIST,
    val statisticsType: TransactionType = TransactionType.EXPENSE,
    val isCategoriesExpanded: Boolean = false,
)
