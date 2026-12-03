package com.meqlause.fintrack.feature.inbox.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.inbox.InboxRoute

public object InboxNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onBack: () -> Unit,
    ) {
        builder.composable<InboxDestination> { InboxRoute(onBack = onBack) }
    }
}
