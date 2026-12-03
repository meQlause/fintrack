package com.meqlause.fintrack.feature.lock.navigation

import kotlinx.serialization.Serializable

@Serializable
public data class PinSetupDestination(
    public val mode: PinSetupMode = PinSetupMode.SET,
)
