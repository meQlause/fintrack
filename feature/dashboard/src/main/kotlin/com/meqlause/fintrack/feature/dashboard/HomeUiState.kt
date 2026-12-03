package com.meqlause.fintrack.feature.dashboard

import com.meqlause.fintrack.core.domain.networth.NetWorth
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.QuickEntry
import com.meqlause.fintrack.core.ui.shortcut.ShortcutTileParams

internal sealed interface HomeUiState {
    data object Loading : HomeUiState

    data class Success(
        val hidden: Boolean,
        val netWorth: NetWorth,
        val drawer: HomeDrawer?,
        val ledger: Ledger,
        val extras: Extras,
    ) : HomeUiState {
        val total: Money get() = ledger.total
        val wallets: List<HomeWallet> get() = ledger.wallets
        val period: HomePeriod get() = ledger.period
        val categories: List<HomeCategoryShare> get() = ledger.categories
        val recent: List<HomeRecent> get() = ledger.recent
        val bills: HomeBills get() = extras.bills
        val inbox: HomeInbox get() = extras.inbox
        val shortcuts: List<ShortcutTileParams> get() = extras.shortcuts
        val removedShortcut: QuickEntry? get() = extras.removedShortcut

        data class Ledger(
            val total: Money,
            val wallets: List<HomeWallet>,
            val period: HomePeriod,
            val categories: List<HomeCategoryShare>,
            val recent: List<HomeRecent>,
        )

        data class Extras(
            val bills: HomeBills = HomeBills(emptyList(), Money(0L)),
            val inbox: HomeInbox = HomeInbox(),
            val shortcuts: List<ShortcutTileParams> = emptyList(),
            val removedShortcut: QuickEntry? = null,
        )
    }
}
