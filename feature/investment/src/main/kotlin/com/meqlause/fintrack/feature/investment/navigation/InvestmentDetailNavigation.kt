package com.meqlause.fintrack.feature.investment.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.investment.detail.InvestmentDetailRoute

public object InvestmentDetailNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onBack: () -> Unit,
        onTransfer: () -> Unit,
    ) {
        builder.composable<InvestmentDetailDestination> {
            InvestmentDetailRoute(onBack = onBack, onTransfer = onTransfer)
        }
    }
}
