package com.meqlause.fintrack.feature.dashboard

import com.meqlause.fintrack.core.model.Appearance
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.StatementStatus
import com.meqlause.fintrack.core.model.WalletId

internal data class HomeBill(
    val walletId: WalletId,
    val name: String,
    val status: StatementStatus,
    val amount: Money,
    val dateLabel: String,
    val appearance: Appearance = Appearance("card", "slate"),
)
