package com.meqlause.fintrack.core.domain.loan

import com.meqlause.fintrack.core.model.LoanDirection
import com.meqlause.fintrack.core.model.TransactionType

internal fun LoanDirection.openingType(): TransactionType =
    when (this) {
        LoanDirection.LENT -> TransactionType.LEND
        LoanDirection.BORROWED -> TransactionType.BORROW
    }

internal fun LoanDirection.repaymentType(): TransactionType =
    when (this) {
        LoanDirection.LENT -> TransactionType.COLLECT
        LoanDirection.BORROWED -> TransactionType.REPAY
    }

internal fun TransactionType.isRepayment(): Boolean = this == TransactionType.COLLECT || this == TransactionType.REPAY
