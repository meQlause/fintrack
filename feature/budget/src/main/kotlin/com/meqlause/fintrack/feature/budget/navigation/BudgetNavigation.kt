package com.meqlause.fintrack.feature.budget.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.budget.BudgetRoute

public object BudgetNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onBack: () -> Unit,
    ) {
        builder.composable<BudgetDestination> { BudgetRoute(onBack = onBack) }
    }
}
