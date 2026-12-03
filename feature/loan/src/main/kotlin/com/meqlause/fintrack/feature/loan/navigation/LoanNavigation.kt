package com.meqlause.fintrack.feature.loan.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.loan.detail.LoanDetailRoute
import com.meqlause.fintrack.feature.loan.list.LoanListRoute

public object LoanNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onBack: () -> Unit,
        onOpenLoan: (Long) -> Unit,
    ) {
        builder.composable<LoanListDestination> {
            LoanListRoute(onBack = onBack, onOpenLoan = onOpenLoan)
        }
        builder.composable<LoanDetailDestination> {
            LoanDetailRoute(onBack = onBack)
        }
    }
}
