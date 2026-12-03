package com.meqlause.fintrack.feature.credit.detail

import com.meqlause.fintrack.core.model.WalletId

internal data class PaySource(
    val walletId: WalletId,
    val name: String,
)
