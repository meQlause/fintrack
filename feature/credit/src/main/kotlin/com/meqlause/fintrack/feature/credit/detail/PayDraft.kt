package com.meqlause.fintrack.feature.credit.detail

import com.meqlause.fintrack.core.model.WalletId

internal data class PayDraft(
    val typedDigits: String,
    val sourceId: WalletId?,
    val failed: Boolean,
)
