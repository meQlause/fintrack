package com.meqlause.fintrack.feature.transaction.shortcut.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.meqlause.fintrack.feature.transaction.shortcut.ShortcutFormRoute

public object ShortcutFormNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onDismiss: () -> Unit,
    ) {
        builder.composable<ShortcutFormDestination> { entry ->
            val destination = entry.toRoute<ShortcutFormDestination>()
            ShortcutFormRoute(quickEntryId = destination.quickEntryId, onDismiss = onDismiss)
        }
    }
}
