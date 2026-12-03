package com.meqlause.fintrack.feature.transaction.history.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.transaction.history.HistoryRoute

public object HistoryNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onOpenTransaction: (Long) -> Unit,
        onAdd: () -> Unit,
    ) {
        builder.composable<HistoryDestination> { HistoryRoute(onOpenTransaction = onOpenTransaction, onAdd = onAdd) }
    }
}
