package com.meqlause.fintrack.feature.wallet

import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.Wallet

internal data class WalletItem(
    val wallet: Wallet,
    val balance: Money,
)
