package com.meqlause.fintrack.di

import android.content.Context
import com.meqlause.fintrack.core.database.FintrackDatabase
import com.meqlause.fintrack.core.database.FintrackDatabaseFactory
import com.meqlause.fintrack.core.database.dao.BudgetAlertLogDao
import com.meqlause.fintrack.core.database.dao.BudgetDao
import com.meqlause.fintrack.core.database.dao.CategoryDao
import com.meqlause.fintrack.core.database.dao.InboxItemDao
import com.meqlause.fintrack.core.database.dao.InstallmentPlanDao
import com.meqlause.fintrack.core.database.dao.LoanDao
import com.meqlause.fintrack.core.database.dao.MerchantRuleDao
import com.meqlause.fintrack.core.database.dao.MonitoredAppDao
import com.meqlause.fintrack.core.database.dao.QuickEntryDao
import com.meqlause.fintrack.core.database.dao.TransactionDao
import com.meqlause.fintrack.core.database.dao.ValuationEntryDao
import com.meqlause.fintrack.core.database.dao.WalletDao
import com.meqlause.fintrack.core.security.AndroidKeystoreWrapper
import com.meqlause.fintrack.core.security.DatabaseKeyProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
    ): FintrackDatabase {
        val keyProvider = DatabaseKeyProvider(context.filesDir, AndroidKeystoreWrapper())
        return FintrackDatabaseFactory.open(context, keyProvider.passphrase())
    }

    @Provides
    fun provideWalletDao(database: FintrackDatabase): WalletDao = database.walletDao()

    @Provides
    fun provideCategoryDao(database: FintrackDatabase): CategoryDao = database.categoryDao()

    @Provides
    fun provideTransactionDao(database: FintrackDatabase): TransactionDao = database.transactionDao()

    @Provides
    fun provideInstallmentPlanDao(database: FintrackDatabase): InstallmentPlanDao = database.installmentPlanDao()

    @Provides
    fun provideBudgetDao(database: FintrackDatabase): BudgetDao = database.budgetDao()

    @Provides
    fun provideBudgetAlertLogDao(database: FintrackDatabase): BudgetAlertLogDao = database.budgetAlertLogDao()

    @Provides
    fun provideQuickEntryDao(database: FintrackDatabase): QuickEntryDao = database.quickEntryDao()

    @Provides
    fun provideInboxItemDao(database: FintrackDatabase): InboxItemDao = database.inboxItemDao()

    @Provides
    fun provideMerchantRuleDao(database: FintrackDatabase): MerchantRuleDao = database.merchantRuleDao()

    @Provides
    fun provideMonitoredAppDao(database: FintrackDatabase): MonitoredAppDao = database.monitoredAppDao()

    @Provides
    fun provideValuationEntryDao(database: FintrackDatabase): ValuationEntryDao = database.valuationEntryDao()

    @Provides
    fun provideLoanDao(database: FintrackDatabase): LoanDao = database.loanDao()
}
