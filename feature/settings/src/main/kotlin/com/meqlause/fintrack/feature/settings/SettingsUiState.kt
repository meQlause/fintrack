package com.meqlause.fintrack.feature.settings

import com.meqlause.fintrack.core.model.ThemeMode

private const val DEFAULT_PERIOD_START_DAY = 1

internal data class SettingsUiState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val periodStartDay: Int = DEFAULT_PERIOD_START_DAY,
    val pinEnabled: Boolean = false,
    val biometric: BiometricState = BiometricState(),
    val hideFromRecents: Boolean = false,
    val sheet: SettingsSheet? = null,
)

internal data class BiometricState(
    val supported: Boolean = false,
    val enabled: Boolean = false,
)
