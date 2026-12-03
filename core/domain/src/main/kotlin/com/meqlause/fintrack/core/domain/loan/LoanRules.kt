package com.meqlause.fintrack.core.domain.loan

import com.meqlause.fintrack.core.domain.transaction.TransactionError
import com.meqlause.fintrack.core.model.Money

internal object LoanRules {
    fun check(draft: LoanDraft): Set<TransactionError> =
        buildSet {
            val amount = draft.principal.rupiah
            if (amount < Money.MIN_TRANSACTION_RUPIAH) add(TransactionError.AMOUNT_REQUIRED)
            if (amount > Money.MAX_TRANSACTION_RUPIAH) add(TransactionError.AMOUNT_TOO_LARGE)
            if (draft.personName.isBlank()) add(TransactionError.PERSON_REQUIRED)
            if (draft.walletId == null) add(TransactionError.WALLET_REQUIRED)
        }
}
