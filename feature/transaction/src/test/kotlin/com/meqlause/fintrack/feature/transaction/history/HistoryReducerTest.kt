package com.meqlause.fintrack.feature.transaction.history

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isNull
import assertk.assertions.isTrue
import com.meqlause.fintrack.core.model.CategoryId
import com.meqlause.fintrack.core.model.HistoryView
import com.meqlause.fintrack.core.model.TransactionType
import com.meqlause.fintrack.core.model.WalletId
import org.junit.Test
import java.time.YearMonth

class HistoryReducerTest {
    private val november = YearMonth.parse("2026-11")
    private val start = HistorySelection(month = november)

    @Test
    fun `given month events when reduced then the month and the picker year move (FR-036)`() {
        val picked =
            start
                .reduce(
                    HistoryEvent.SheetOpened(HistorySheet.MONTH),
                ).reduce(HistoryEvent.MonthPicked(YearMonth.parse("2026-03")))
        assertThat(picked.month).isEqualTo(YearMonth.parse("2026-03"))
        assertThat(picked.sheet).isNull()
        assertThat(start.reduce(HistoryEvent.PreviousMonth).month).isEqualTo(YearMonth.parse("2026-10"))
        assertThat(start.reduce(HistoryEvent.NextMonth).month).isEqualTo(YearMonth.parse("2026-12"))
        assertThat(start.reduce(HistoryEvent.YearShifted(-1)).pickerYear).isEqualTo(2025)
    }

    @Test
    fun `given the period picker when a month and all days are picked then the filter and sheet follow (S-05)`() {
        val open = start.reduce(HistoryEvent.DayPicked(18)).reduce(HistoryEvent.SheetOpened(HistorySheet.MONTH))
        val shown = open.reduce(HistoryEvent.MonthShown(YearMonth.parse("2025-03")))
        assertThat(shown.month).isEqualTo(YearMonth.parse("2025-03"))
        assertThat(shown.pickerYear).isEqualTo(2025)
        assertThat(shown.sheet).isEqualTo(HistorySheet.MONTH)
        assertThat(shown.filter.dayOfMonth).isNull()
        val closed = open.reduce(HistoryEvent.AllDaysPicked)
        assertThat(closed.filter.dayOfMonth).isNull()
        assertThat(closed.sheet).isNull()
    }

    @Test
    fun `given filter events when reduced then each sets its own field (FR-037)`() {
        val open = start.reduce(HistoryEvent.SheetOpened(HistorySheet.WALLET))
        assertThat(open.sheet).isEqualTo(HistorySheet.WALLET)
        assertThat(
            start.reduce(HistoryEvent.TypePicked(HistoryTypeFilter.INCOME)).filter.type,
        ).isEqualTo(HistoryTypeFilter.INCOME)
        val wallet = open.reduce(HistoryEvent.WalletPicked(WalletId(3L)))
        assertThat(wallet.filter.walletId).isEqualTo(WalletId(3L))
        assertThat(wallet.sheet).isNull()
        val category = open.reduce(HistoryEvent.CategoryPicked(CategoryId(4L)))
        assertThat(category.filter.categoryId).isEqualTo(CategoryId(4L))
        val dayPick = start.reduce(HistoryEvent.DayPicked(18))
        assertThat(dayPick.filter.dayOfMonth).isEqualTo(18)
        assertThat(dayPick.reduce(HistoryEvent.DayPicked(18)).filter.dayOfMonth).isNull()
        assertThat(start.reduce(HistoryEvent.QueryChanged("kopi")).filter.query).isEqualTo("kopi")
    }

    @Test
    fun `given search and sheet events when reduced then the field and the sheets follow (S-05)`() {
        val searching = start.reduce(HistoryEvent.SearchToggled).reduce(HistoryEvent.QueryChanged("kopi"))
        assertThat(searching.isSearchOpen).isTrue()
        val closed = searching.reduce(HistoryEvent.SearchToggled)
        assertThat(closed.isSearchOpen).isFalse()
        assertThat(closed.filter.query).isEqualTo("")
        val sheet = start.reduce(HistoryEvent.SheetOpened(HistorySheet.DAY))
        assertThat(sheet.sheet).isEqualTo(HistorySheet.DAY)
        assertThat(sheet.pickerYear).isEqualTo(2026)
        assertThat(sheet.reduce(HistoryEvent.SheetDismissed).sheet).isNull()
    }

    @Test
    fun `given statistics events when reduced then the view and the drill down follow (S-08)`() {
        val stats = start.reduce(HistoryEvent.ViewPicked(HistoryView.STATISTICS))
        assertThat(stats.view).isEqualTo(HistoryView.STATISTICS)
        assertThat(stats.reduce(HistoryEvent.StatisticsTypePicked(TransactionType.INCOME)).statisticsType)
            .isEqualTo(TransactionType.INCOME)
        assertThat(stats.reduce(HistoryEvent.CategoriesToggled).isCategoriesExpanded).isTrue()
        val drilled =
            stats
                .reduce(
                    HistoryEvent.SearchToggled,
                ).reduce(HistoryEvent.CategoryDrilled(CategoryId(9L), HistoryTypeFilter.EXPENSE))
        assertThat(drilled.view).isEqualTo(HistoryView.LIST)
        assertThat(drilled.isSearchOpen).isFalse()
        assertThat(drilled.filter).isEqualTo(HistoryFilter(HistoryTypeFilter.EXPENSE, categoryId = CategoryId(9L)))
    }

    @Test
    fun `given filters when asked then the flags follow the narrowed fields (FR-037)`() {
        assertThat(HistoryFilter().isActive).isFalse()
        assertThat(HistoryFilter().hasEntryFilter).isFalse()
        assertThat(HistoryFilter(type = HistoryTypeFilter.TRANSFER).isActive).isTrue()
        assertThat(HistoryFilter(walletId = WalletId(1L)).hasEntryFilter).isTrue()
        assertThat(HistoryFilter(categoryId = CategoryId(1L)).isActive).isTrue()
        assertThat(HistoryFilter(dayOfMonth = 3).hasEntryFilter).isTrue()
        assertThat(HistoryFilter(query = " ").isActive).isFalse()
        assertThat(HistoryFilter(query = "a").isActive).isTrue()
    }

    @Test
    fun `given the type tabs when asked then each accepts its own type (FR-037)`() {
        TransactionType.entries.forEach { assertThat(HistoryTypeFilter.EVERY.accepts(it)).isTrue() }
        assertThat(HistoryTypeFilter.EXPENSE.accepts(TransactionType.INCOME)).isFalse()
        assertThat(HistoryTypeFilter.INCOME.accepts(TransactionType.INCOME)).isTrue()
        assertThat(HistoryTypeFilter.TRANSFER.accepts(TransactionType.TRANSFER)).isTrue()
        assertThat(HistoryTypeFilter.TRANSFER.accepts(TransactionType.EXPENSE)).isFalse()
    }

    @Test
    fun `given percent changes when worded then arrows and zero read right (FR-062)`() {
        assertThat(percentText(12L)).isEqualTo("▲ 12%")
        assertThat(percentText(-7L)).isEqualTo("▼ 7%")
        assertThat(percentText(0L)).isEqualTo("0%")
    }
}
