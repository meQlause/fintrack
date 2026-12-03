package com.meqlause.fintrack.feature.settings.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.settings.MonitoredAppsRoute

public object MonitoredAppsNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onBack: () -> Unit,
    ) {
        builder.composable<MonitoredAppsDestination> {
            MonitoredAppsRoute(onBack = onBack)
        }
    }
}
