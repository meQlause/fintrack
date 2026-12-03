package com.meqlause.fintrack.feature.transaction.history

import com.meqlause.fintrack.core.model.TransactionType
import com.meqlause.fintrack.feature.transaction.R

internal enum class HistoryTypeFilter(
    val labelRes: Int,
) {
    EVERY(R.string.history_type_every),
    EXPENSE(R.string.history_type_expense),
    INCOME(R.string.history_type_income),
    TRANSFER(R.string.transaction_type_transfer),
    ;

    fun accepts(type: TransactionType): Boolean =
        when (this) {
            EVERY -> true
            EXPENSE -> type == TransactionType.EXPENSE
            INCOME -> type == TransactionType.INCOME
            TRANSFER -> type == TransactionType.TRANSFER
        }
}
