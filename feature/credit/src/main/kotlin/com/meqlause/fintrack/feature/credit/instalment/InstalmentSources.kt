package com.meqlause.fintrack.feature.credit.instalment

import com.meqlause.fintrack.core.domain.repository.InstallmentPlanRepository
import com.meqlause.fintrack.core.domain.repository.TransactionRepository
import com.meqlause.fintrack.core.domain.repository.WalletRepository
import javax.inject.Inject

internal class InstalmentSources
    @Inject
    constructor(
        val plans: InstallmentPlanRepository,
        val transactions: TransactionRepository,
        val wallets: WalletRepository,
    )
