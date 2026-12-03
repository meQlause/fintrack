package com.meqlause.fintrack.feature.settings

public data class SettingsSecurityCallbacks(
    val onOpenPinSetup: () -> Unit = {},
    val onOpenPinChange: () -> Unit = {},
    val onOpenPinRemove: () -> Unit = {},
    val onToggleBiometric: (Boolean) -> Unit = {},
)
