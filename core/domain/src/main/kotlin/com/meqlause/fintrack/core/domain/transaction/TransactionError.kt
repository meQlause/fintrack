package com.meqlause.fintrack.core.domain.transaction

/** FR-030..FR-032: why a transaction draft cannot be stored; the feature maps each value to one Indonesian message. */
public enum class TransactionError {
    AMOUNT_REQUIRED,

    AMOUNT_TOO_LARGE,

    FEE_INVALID,

    WALLET_REQUIRED,

    TARGET_WALLET_REQUIRED,

    CATEGORY_REQUIRED,

    CATEGORY_KIND_MISMATCH,

    SAME_WALLET,

    CREDIT_SOURCE_NOT_ALLOWED,

    DATE_TOO_FAR,

    PERSON_REQUIRED,
}
