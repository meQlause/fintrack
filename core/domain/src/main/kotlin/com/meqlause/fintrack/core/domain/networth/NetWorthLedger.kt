package com.meqlause.fintrack.core.domain.networth

import com.meqlause.fintrack.core.model.InstallmentPlan
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.Transaction
import com.meqlause.fintrack.core.model.Wallet
import com.meqlause.fintrack.core.model.WalletId

internal data class NetWorthLedger(
    val wallets: List<Wallet>,
    val moneyByWallet: Map<WalletId, Money>,
    val transactions: List<Transaction>,
    val plans: List<InstallmentPlan>,
)
