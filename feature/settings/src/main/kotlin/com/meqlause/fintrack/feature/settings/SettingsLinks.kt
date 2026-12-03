package com.meqlause.fintrack.feature.settings

public data class SettingsLinks(
    val onBack: () -> Unit = {},
    val onOpenCategories: () -> Unit = {},
    val onOpenBudgets: () -> Unit = {},
    val onOpenMonitoredApps: () -> Unit = {},
    val onOpenAbout: () -> Unit = {},
    val onOpenBatteryHelp: () -> Unit = {},
)
