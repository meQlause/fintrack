package com.meqlause.fintrack.feature.transaction.history

import com.meqlause.fintrack.core.model.CategoryId
import com.meqlause.fintrack.core.model.HistoryView
import com.meqlause.fintrack.core.model.TransactionType
import com.meqlause.fintrack.core.model.WalletId
import java.time.YearMonth

internal sealed interface HistoryEvent {
    data class MonthPicked(
        val month: YearMonth,
    ) : HistoryEvent

    data class MonthShown(
        val month: YearMonth,
    ) : HistoryEvent

    data object AllDaysPicked : HistoryEvent

    data object PreviousMonth : HistoryEvent

    data object NextMonth : HistoryEvent

    data class YearShifted(
        val delta: Int,
    ) : HistoryEvent

    data class TypePicked(
        val type: HistoryTypeFilter,
    ) : HistoryEvent

    data class WalletPicked(
        val walletId: WalletId?,
    ) : HistoryEvent

    data class CategoryPicked(
        val categoryId: CategoryId?,
    ) : HistoryEvent

    data class DayPicked(
        val dayOfMonth: Int,
    ) : HistoryEvent

    data class QueryChanged(
        val query: String,
    ) : HistoryEvent

    data object SearchToggled : HistoryEvent

    data class SheetOpened(
        val sheet: HistorySheet,
    ) : HistoryEvent

    data object SheetDismissed : HistoryEvent

    data class ViewPicked(
        val view: HistoryView,
    ) : HistoryEvent

    data class StatisticsTypePicked(
        val type: TransactionType,
    ) : HistoryEvent

    data object CategoriesToggled : HistoryEvent

    data class CategoryDrilled(
        val categoryId: CategoryId,
        val type: HistoryTypeFilter,
    ) : HistoryEvent
}
