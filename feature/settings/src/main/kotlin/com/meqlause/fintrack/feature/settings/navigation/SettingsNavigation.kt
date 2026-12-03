package com.meqlause.fintrack.feature.settings.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.feature.settings.SettingsLinks
import com.meqlause.fintrack.feature.settings.SettingsRoute
import com.meqlause.fintrack.feature.settings.SettingsSecurityCallbacks

public object SettingsNavigation {
    public fun register(
        builder: NavGraphBuilder,
        links: SettingsLinks,
        pins: SettingsSecurityCallbacks,
    ) {
        builder.composable<SettingsDestination> {
            SettingsRoute(links = links, pins = pins)
        }
    }
}
