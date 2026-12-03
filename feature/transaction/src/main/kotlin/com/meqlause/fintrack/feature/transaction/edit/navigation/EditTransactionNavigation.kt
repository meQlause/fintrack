package com.meqlause.fintrack.feature.transaction.edit.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.meqlause.fintrack.feature.transaction.edit.EditTransactionRoute

public object EditTransactionNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onDismiss: () -> Unit,
    ) {
        builder.composable<EditTransactionDestination> { entry ->
            val destination = entry.toRoute<EditTransactionDestination>()
            EditTransactionRoute(
                transactionId = destination.transactionId,
                quickEntryId = destination.quickEntryId,
                onDismiss = onDismiss,
            )
        }
    }
}
