package com.meqlause.fintrack.feature.dashboard.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.dashboard.HomeEntryLinks
import com.meqlause.fintrack.feature.dashboard.HomeHostLinks
import com.meqlause.fintrack.feature.dashboard.HomeRoute

public object HomeNavigation {
    public fun register(
        builder: NavGraphBuilder,
        host: HomeHostLinks,
        entry: HomeEntryLinks,
    ) {
        builder.composable<HomeDestination> {
            HomeRoute(host = host, entry = entry)
        }
    }
}
