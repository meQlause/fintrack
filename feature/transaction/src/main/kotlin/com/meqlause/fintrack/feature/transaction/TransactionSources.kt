package com.meqlause.fintrack.feature.transaction

import com.meqlause.fintrack.core.domain.repository.CategoryRepository
import com.meqlause.fintrack.core.domain.repository.SettingsRepository
import com.meqlause.fintrack.core.domain.repository.TransactionRepository
import com.meqlause.fintrack.core.domain.repository.WalletRepository
import javax.inject.Inject

internal class TransactionSources
    @Inject
    constructor(
        val transactions: TransactionRepository,
        val wallets: WalletRepository,
        val categories: CategoryRepository,
        val settings: SettingsRepository,
    )
