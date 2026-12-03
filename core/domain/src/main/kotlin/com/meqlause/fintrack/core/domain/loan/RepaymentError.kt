package com.meqlause.fintrack.core.domain.loan

/** FR-152: why a repayment cannot be recorded; the feature maps each value to one Indonesian message */
public enum class RepaymentError {
    AMOUNT_REQUIRED,

    AMOUNT_ABOVE_OUTSTANDING,

    WALLET_REQUIRED,

    LOAN_CLOSED,

    LOAN_NOT_FOUND,
}
