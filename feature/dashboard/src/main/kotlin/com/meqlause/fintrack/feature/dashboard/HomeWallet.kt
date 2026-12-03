package com.meqlause.fintrack.feature.dashboard

import com.meqlause.fintrack.core.model.Appearance
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.WalletId

internal data class HomeWallet(
    val walletId: WalletId,
    val name: String,
    val balance: Money,
    val isCredit: Boolean = false,
    val appearance: Appearance = Appearance("wallet", "gray"),
    val countsInSaldo: Boolean = !isCredit,
)
