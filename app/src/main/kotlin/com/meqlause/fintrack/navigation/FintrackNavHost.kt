package com.meqlause.fintrack.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.model.WalletType
import com.meqlause.fintrack.feature.budget.navigation.BudgetDestination
import com.meqlause.fintrack.feature.budget.navigation.BudgetNavigation
import com.meqlause.fintrack.feature.category.navigation.CategoryDestination
import com.meqlause.fintrack.feature.category.navigation.CategoryNavigation
import com.meqlause.fintrack.feature.credit.navigation.CreditDetailDestination
import com.meqlause.fintrack.feature.credit.navigation.CreditNavigation
import com.meqlause.fintrack.feature.credit.navigation.InstalmentDetailDestination
import com.meqlause.fintrack.feature.credit.navigation.InstalmentListDestination
import com.meqlause.fintrack.feature.dashboard.HomeEntryLinks
import com.meqlause.fintrack.feature.dashboard.HomeHostLinks
import com.meqlause.fintrack.feature.dashboard.navigation.HomeDestination
import com.meqlause.fintrack.feature.dashboard.navigation.HomeNavigation
import com.meqlause.fintrack.feature.inbox.navigation.InboxDestination
import com.meqlause.fintrack.feature.inbox.navigation.InboxNavigation
import com.meqlause.fintrack.feature.investment.navigation.InvestmentDetailDestination
import com.meqlause.fintrack.feature.investment.navigation.InvestmentDetailNavigation
import com.meqlause.fintrack.feature.investment.navigation.InvestmentNavigation
import com.meqlause.fintrack.feature.loan.navigation.LoanDetailDestination
import com.meqlause.fintrack.feature.loan.navigation.LoanListDestination
import com.meqlause.fintrack.feature.loan.navigation.LoanNavigation
import com.meqlause.fintrack.feature.lock.navigation.PinSetupDestination
import com.meqlause.fintrack.feature.lock.navigation.PinSetupMode
import com.meqlause.fintrack.feature.lock.navigation.PinSetupNavigation
import com.meqlause.fintrack.feature.onboarding.OnboardingDestination
import com.meqlause.fintrack.feature.onboarding.OnboardingGraph
import com.meqlause.fintrack.feature.settings.SettingsLinks
import com.meqlause.fintrack.feature.settings.SettingsSecurityCallbacks
import com.meqlause.fintrack.feature.settings.navigation.AboutDestination
import com.meqlause.fintrack.feature.settings.navigation.AboutNavigation
import com.meqlause.fintrack.feature.settings.navigation.BatteryHelpDestination
import com.meqlause.fintrack.feature.settings.navigation.BatteryHelpNavigation
import com.meqlause.fintrack.feature.settings.navigation.MonitoredAppsDestination
import com.meqlause.fintrack.feature.settings.navigation.MonitoredAppsNavigation
import com.meqlause.fintrack.feature.settings.navigation.SettingsDestination
import com.meqlause.fintrack.feature.settings.navigation.SettingsNavigation
import com.meqlause.fintrack.feature.transaction.detail.navigation.TransactionDetailDestination
import com.meqlause.fintrack.feature.transaction.detail.navigation.TransactionDetailNavigation
import com.meqlause.fintrack.feature.transaction.edit.navigation.EditTransactionDestination
import com.meqlause.fintrack.feature.transaction.edit.navigation.EditTransactionNavigation
import com.meqlause.fintrack.feature.transaction.history.navigation.HistoryNavigation
import com.meqlause.fintrack.feature.transaction.shortcut.navigation.ShortcutFormDestination
import com.meqlause.fintrack.feature.transaction.shortcut.navigation.ShortcutFormNavigation
import com.meqlause.fintrack.feature.wallet.navigation.WalletDetailDestination
import com.meqlause.fintrack.feature.wallet.navigation.WalletDetailNavigation
import com.meqlause.fintrack.feature.wallet.navigation.WalletNavigation

@Composable
internal fun FintrackNavHost(
    navController: NavHostController,
    onboardingNeeded: Boolean,
    modifier: Modifier = Modifier,
) {
    val quick = FintrackTheme.motion.quick
    val fade = tween<Float>(durationMillis = quick.durationMillis, easing = quick.easing)
    NavHost(
        navController = navController,
        startDestination = if (onboardingNeeded) OnboardingDestination else HomeDestination,
        modifier = modifier,
        enterTransition = { fadeIn(fade) },
        exitTransition = { fadeOut(fade) },
    ) {
        fintrackGraph(navController)
    }
}

private fun NavGraphBuilder.fintrackGraph(navController: NavHostController) {
    startGraph(navController)
    walletGraph(navController)
    creditAndLoanGraph(navController)
    settingsGraph(navController)
    utilityGraph(navController)
    transactionGraph(navController)
}

private fun NavGraphBuilder.startGraph(navController: NavHostController) {
    onboardingGraph(navController)
    homeGraph(navController)
}

private fun NavGraphBuilder.onboardingGraph(navController: NavHostController) {
    OnboardingGraph.register(
        builder = this,
        onFinished = {
            navController.navigate(HomeDestination) {
                popUpTo<OnboardingDestination> { inclusive = true }
            }
        },
        onSetupPin = { navController.navigate(PinSetupDestination(PinSetupMode.SET)) },
    )
    PinSetupNavigation.register(
        builder = this,
        onDone = { navController.popBackStack() },
        onCancel = { navController.popBackStack() },
    )
}

private fun NavGraphBuilder.homeGraph(navController: NavHostController) {
    HomeNavigation.register(
        builder = this,
        host =
            HomeHostLinks(
                onOpenSettings = { navController.navigate(SettingsDestination) },
                onOpenInbox = { navController.navigate(InboxDestination) },
                onOpenWallet = { navController.navigate(WalletDetailDestination(it.value)) },
                onOpenCreditWallet = { navController.navigate(CreditDetailDestination(it.value)) },
                onOpenWallets = { MainTab.WALLET.navigateFrom(navController) },
                onOpenTransaction = { navController.navigate(TransactionDetailDestination(transactionId = it.value)) },
            ),
        entry =
            HomeEntryLinks(
                onOpenHistory = { MainTab.HISTORY.navigateFrom(navController) },
                onOpenInstalments = { navController.navigate(InstalmentListDestination) },
                onOpenLoans = { navController.navigate(LoanListDestination) },
                onNewShortcut = { navController.navigate(ShortcutFormDestination()) },
                onEditShortcut = { navController.navigate(ShortcutFormDestination(quickEntryId = it.value)) },
                onApplyShortcut = { navController.navigate(EditTransactionDestination(quickEntryId = it.value)) },
            ),
    )
}

private fun NavGraphBuilder.transactionGraph(navController: NavHostController) {
    HistoryNavigation.register(
        builder = this,
        onOpenTransaction = { id -> navController.navigate(TransactionDetailDestination(transactionId = id)) },
        onAdd = { navController.navigate(EditTransactionDestination()) },
    )
    TransactionDetailNavigation.register(
        builder = this,
        onBack = { navController.popBackStack() },
        onEdit = { id -> navController.navigate(EditTransactionDestination(transactionId = id)) },
        onShortcuts = { navController.navigate(EditTransactionDestination()) },
    )
    EditTransactionNavigation.register(builder = this, onDismiss = { navController.popBackStack() })
    ShortcutFormNavigation.register(builder = this, onDismiss = { navController.popBackStack() })
}

private fun NavGraphBuilder.walletGraph(navController: NavHostController) {
    InvestmentNavigation.register(
        builder = this,
        onOpenAccount = { navController.navigate(InvestmentDetailDestination(it.value)) },
    )
    InvestmentDetailNavigation.register(
        builder = this,
        onBack = { navController.popBackStack() },
        onTransfer = { navController.navigate(EditTransactionDestination()) },
    )
    WalletNavigation.register(
        builder = this,
        onOpenDetail = { id, type ->
            if (type.isCredit()) {
                navController.navigate(CreditDetailDestination(id.value))
            } else {
                navController.navigate(WalletDetailDestination(id.value))
            }
        },
        onOpenLoans = { navController.navigate(LoanListDestination) },
    )
    WalletDetailNavigation.register(
        builder = this,
        onBack = { navController.popBackStack() },
        onUse = { navController.navigate(EditTransactionDestination()) },
        onTransfer = { navController.navigate(EditTransactionDestination()) },
    )
}

private fun NavGraphBuilder.creditAndLoanGraph(navController: NavHostController) {
    CreditNavigation.register(
        builder = this,
        onBack = { navController.popBackStack() },
        onOpenInstalment = { planId -> navController.navigate(InstalmentDetailDestination(planId)) },
        onOpenInstalments = { navController.navigate(InstalmentListDestination) },
    )
    LoanNavigation.register(
        builder = this,
        onBack = { navController.popBackStack() },
        onOpenLoan = { loanId -> navController.navigate(LoanDetailDestination(loanId)) },
    )
}

private fun NavGraphBuilder.settingsGraph(navController: NavHostController) {
    SettingsNavigation.register(
        builder = this,
        links =
            SettingsLinks(
                onBack = { navController.popBackStack() },
                onOpenCategories = { navController.navigate(CategoryDestination) },
                onOpenBudgets = { navController.navigate(BudgetDestination) },
                onOpenMonitoredApps = { navController.navigate(MonitoredAppsDestination) },
                onOpenAbout = { navController.navigate(AboutDestination) },
                onOpenBatteryHelp = { navController.navigate(BatteryHelpDestination) },
            ),
        pins =
            SettingsSecurityCallbacks(
                onOpenPinSetup = { navController.navigate(PinSetupDestination(PinSetupMode.SET)) },
                onOpenPinChange = { navController.navigate(PinSetupDestination(PinSetupMode.CHANGE)) },
                onOpenPinRemove = { navController.navigate(PinSetupDestination(PinSetupMode.REMOVE)) },
            ),
    )
    BudgetNavigation.register(builder = this, onBack = { navController.popBackStack() })
}

private fun NavGraphBuilder.utilityGraph(navController: NavHostController) {
    MonitoredAppsNavigation.register(builder = this, onBack = { navController.popBackStack() })
    AboutNavigation.register(builder = this, onBack = { navController.popBackStack() })
    BatteryHelpNavigation.register(builder = this, onBack = { navController.popBackStack() })
    CategoryNavigation.register(builder = this, onBack = { navController.popBackStack() })
    InboxNavigation.register(builder = this, onBack = { navController.popBackStack() })
}

private fun WalletType.isCredit(): Boolean = this == WalletType.CREDIT_CARD || this == WalletType.PAYLATER
