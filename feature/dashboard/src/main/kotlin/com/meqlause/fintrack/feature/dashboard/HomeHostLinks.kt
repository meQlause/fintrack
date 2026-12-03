package com.meqlause.fintrack.feature.dashboard

import com.meqlause.fintrack.core.model.TransactionId
import com.meqlause.fintrack.core.model.WalletId

public data class HomeHostLinks(
    val onOpenSettings: () -> Unit = {},
    val onOpenInbox: () -> Unit = {},
    val onOpenWallet: (WalletId) -> Unit = {},
    val onOpenCreditWallet: (WalletId) -> Unit = {},
    val onOpenWallets: () -> Unit = {},
    val onOpenTransaction: (TransactionId) -> Unit = {},
)
