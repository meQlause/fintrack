package com.meqlause.fintrack.feature.lock.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.lock.PinSetupRoute

public object PinSetupNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onDone: () -> Unit,
        onCancel: () -> Unit,
    ) {
        builder.composable<PinSetupDestination> {
            PinSetupRoute(onDone = onDone, onCancel = onCancel)
        }
    }
}
