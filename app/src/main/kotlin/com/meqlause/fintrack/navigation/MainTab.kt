package com.meqlause.fintrack.navigation

import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavOptionsBuilder
import com.meqlause.fintrack.R
import com.meqlause.fintrack.feature.dashboard.navigation.HomeDestination
import com.meqlause.fintrack.feature.investment.navigation.InvestmentDestination
import com.meqlause.fintrack.feature.transaction.history.navigation.HistoryDestination
import com.meqlause.fintrack.feature.wallet.navigation.WalletDestination
import com.meqlause.fintrack.core.designsystem.R as DesignR

enum class MainTab(
    val labelRes: Int,
    val iconRes: Int,
) {
    HOME(R.string.tab_home, DesignR.drawable.ic_home),
    HISTORY(R.string.tab_history, DesignR.drawable.ic_history),
    INVESTMENT(R.string.tab_investment, DesignR.drawable.ic_trend),
    WALLET(R.string.tab_wallet, DesignR.drawable.ic_wallet),
    ;

    fun isSelectedIn(destination: NavDestination?): Boolean = destination?.route == routeName()

    private fun routeName(): String =
        when (this) {
            HOME -> HomeDestination::class.java.name
            HISTORY -> HistoryDestination::class.java.name
            INVESTMENT -> InvestmentDestination::class.java.name
            WALLET -> WalletDestination::class.java.name
        }

    fun navigateFrom(controller: NavHostController) {
        val options: NavOptionsBuilder.() -> Unit = {
            popUpTo(controller.graph.startDestinationId) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
        when (this) {
            HOME -> controller.navigate(HomeDestination, options)
            HISTORY -> controller.navigate(HistoryDestination, options)
            INVESTMENT -> controller.navigate(InvestmentDestination, options)
            WALLET -> controller.navigate(WalletDestination, options)
        }
    }

    companion object {
        fun showsBarOn(destination: NavDestination?): Boolean = entries.any { it.isSelectedIn(destination) }
    }
}
