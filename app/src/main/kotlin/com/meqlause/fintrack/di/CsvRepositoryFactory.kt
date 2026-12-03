package com.meqlause.fintrack.di

import com.meqlause.fintrack.core.backup.FileTransactionCsvRepository
import com.meqlause.fintrack.core.common.coroutines.IoDispatcher
import com.meqlause.fintrack.core.domain.port.BackupFiles
import com.meqlause.fintrack.core.domain.repository.CategoryRepository
import com.meqlause.fintrack.core.domain.repository.LoanRepository
import com.meqlause.fintrack.core.domain.repository.TransactionCsvRepository
import com.meqlause.fintrack.core.domain.repository.TransactionRepository
import com.meqlause.fintrack.core.domain.repository.WalletRepository
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

internal class CsvRepositoryFactory
    @Inject
    constructor(
        private val transactions: TransactionRepository,
        private val wallets: WalletRepository,
        private val categories: CategoryRepository,
        private val loans: LoanRepository,
        private val files: BackupFiles,
        @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    ) {
        fun create(): TransactionCsvRepository =
            FileTransactionCsvRepository(transactions, wallets, categories, loans, files, ioDispatcher)
    }
