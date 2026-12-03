package com.meqlause.fintrack.core.ui.transaction

import com.meqlause.fintrack.core.model.Appearance
import com.meqlause.fintrack.core.model.TransactionType

object RowAppearance {
    fun forType(
        type: TransactionType,
        categoryAppearance: Appearance?,
    ): Appearance =
        when (type) {
            TransactionType.EXPENSE, TransactionType.INCOME -> categoryAppearance ?: Appearance("other", "gray")
            TransactionType.TRANSFER -> Appearance("transfer", "blue")
            else -> Appearance("person", "gray")
        }
}
