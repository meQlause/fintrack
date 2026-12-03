package com.meqlause.fintrack.feature.transaction.history

import com.meqlause.fintrack.core.model.CategoryId
import com.meqlause.fintrack.core.model.WalletId

internal data class HistoryFilter(
    val type: HistoryTypeFilter = HistoryTypeFilter.EVERY,
    val walletId: WalletId? = null,
    val categoryId: CategoryId? = null,
    val dayOfMonth: Int? = null,
    val query: String = "",
) {
    val hasEntryFilter: Boolean
        get() = walletId != null || categoryId != null || dayOfMonth != null

    val isActive: Boolean
        get() =
            type != HistoryTypeFilter.EVERY ||
                walletId != null ||
                categoryId != null ||
                dayOfMonth != null ||
                query.isNotBlank()
}
