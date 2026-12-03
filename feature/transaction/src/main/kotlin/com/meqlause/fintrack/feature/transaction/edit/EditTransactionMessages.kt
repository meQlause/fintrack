package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.domain.transaction.TransactionError
import com.meqlause.fintrack.feature.transaction.R

private val MESSAGES: Map<TransactionError, Int> =
    mapOf(
        TransactionError.AMOUNT_REQUIRED to R.string.transaction_error_amount_required,
        TransactionError.AMOUNT_TOO_LARGE to R.string.transaction_error_amount_too_large,
        TransactionError.FEE_INVALID to R.string.transaction_error_fee_invalid,
        TransactionError.WALLET_REQUIRED to R.string.transaction_error_wallet_required,
        TransactionError.TARGET_WALLET_REQUIRED to R.string.transaction_error_target_wallet_required,
        TransactionError.CATEGORY_REQUIRED to R.string.transaction_error_category_required,
        TransactionError.CATEGORY_KIND_MISMATCH to R.string.transaction_error_category_kind_mismatch,
        TransactionError.SAME_WALLET to R.string.transaction_error_same_wallet,
        TransactionError.CREDIT_SOURCE_NOT_ALLOWED to R.string.transaction_error_credit_source,
        TransactionError.DATE_TOO_FAR to R.string.transaction_error_date_too_far,
        TransactionError.PERSON_REQUIRED to R.string.transaction_error_person_required,
    )

internal fun TransactionError.messageRes(): Int = MESSAGES.getValue(this)
