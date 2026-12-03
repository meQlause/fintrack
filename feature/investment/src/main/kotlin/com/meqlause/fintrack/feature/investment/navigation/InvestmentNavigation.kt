package com.meqlause.fintrack.feature.investment.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.core.model.WalletId
import com.meqlause.fintrack.feature.investment.InvestmentRoute

public object InvestmentNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onOpenAccount: (WalletId) -> Unit,
    ) {
        builder.composable<InvestmentDestination> { InvestmentRoute(onOpenAccount = onOpenAccount) }
    }
}
