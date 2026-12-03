package com.meqlause.fintrack.core.testing.contract

import com.meqlause.fintrack.core.domain.repository.BudgetRepository
import com.meqlause.fintrack.core.domain.repository.CategoryRepository
import com.meqlause.fintrack.core.domain.repository.InboxRepository
import com.meqlause.fintrack.core.domain.repository.InstallmentPlanRepository
import com.meqlause.fintrack.core.domain.repository.LoanRepository
import com.meqlause.fintrack.core.domain.repository.MerchantRuleRepository
import com.meqlause.fintrack.core.domain.repository.MonitoredAppRepository
import com.meqlause.fintrack.core.domain.repository.QuickEntryRepository
import com.meqlause.fintrack.core.domain.repository.SettingsRepository
import com.meqlause.fintrack.core.domain.repository.TransactionRepository
import com.meqlause.fintrack.core.domain.repository.ValuationRepository
import com.meqlause.fintrack.core.domain.repository.WalletRepository

public interface RepositoryFixture {
    public val wallets: WalletRepository

    public val categories: CategoryRepository

    public val transactions: TransactionRepository

    public val budgets: BudgetRepository

    public val inbox: InboxRepository

    public val merchantRules: MerchantRuleRepository

    public val monitoredApps: MonitoredAppRepository

    public val installmentPlans: InstallmentPlanRepository

    public val loans: LoanRepository

    public val valuations: ValuationRepository

    public val quickEntries: QuickEntryRepository

    public val settings: SettingsRepository

    public fun close()
}
