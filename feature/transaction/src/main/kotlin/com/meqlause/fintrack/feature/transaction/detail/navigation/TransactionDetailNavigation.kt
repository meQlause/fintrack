package com.meqlause.fintrack.feature.transaction.detail.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.meqlause.fintrack.feature.transaction.detail.TransactionDetailRoute

public object TransactionDetailNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onBack: () -> Unit,
        onEdit: (Long) -> Unit,
        onShortcuts: () -> Unit,
    ) {
        builder.composable<TransactionDetailDestination> { entry ->
            val destination = entry.toRoute<TransactionDetailDestination>()
            TransactionDetailRoute(
                transactionId = destination.transactionId,
                onBack = onBack,
                onEdit = onEdit,
                onShortcuts = onShortcuts,
            )
        }
    }
}
