package com.meqlause.fintrack.feature.settings

import com.meqlause.fintrack.core.model.ThemeMode

internal data class SettingsCallbacks(
    val links: SettingsLinks = SettingsLinks(),
    val security: SettingsSecurityCallbacks = SettingsSecurityCallbacks(),
    val preferences: SettingsPreferenceCallbacks = SettingsPreferenceCallbacks(),
    val backup: SettingsBackupCallbacks = SettingsBackupCallbacks(),
)

internal data class SettingsPreferenceCallbacks(
    val onOpenSheet: (SettingsSheet) -> Unit = {},
    val onPickThemeMode: (ThemeMode) -> Unit = {},
    val onPickPeriodStartDay: (Int) -> Unit = {},
    val onDismissSheet: () -> Unit = {},
    val onToggleHideFromRecents: (Boolean) -> Unit = {},
)

internal data class SettingsBackupCallbacks(
    val onBackupCreate: () -> Unit = {},
    val onBackupRestore: () -> Unit = {},
    val onBackupReminder: () -> Unit = {},
    val onBackupCsv: () -> Unit = {},
)
