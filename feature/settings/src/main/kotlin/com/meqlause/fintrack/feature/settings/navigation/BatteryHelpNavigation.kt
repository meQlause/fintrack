package com.meqlause.fintrack.feature.settings.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.settings.BatteryHelpRoute

public object BatteryHelpNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onBack: () -> Unit,
    ) {
        builder.composable<BatteryHelpDestination> {
            BatteryHelpRoute(onBack = onBack)
        }
    }
}
