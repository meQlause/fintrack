package com.meqlause.fintrack.feature.settings

import com.meqlause.fintrack.core.model.ThemeMode
import java.time.LocalDate

private const val DEFAULT_PERIOD_START_DAY = 1

internal data class SettingsUiState(
    val period: PeriodPick,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val pinEnabled: Boolean = false,
    val biometric: BiometricState = BiometricState(),
    val hideFromRecents: Boolean = false,
    val sheet: SettingsSheet? = null,
) {
    val periodStartDay: Int get() = period.startDay
    val today: LocalDate get() = period.today
}

internal data class PeriodPick(
    val startDay: Int = DEFAULT_PERIOD_START_DAY,
    val today: LocalDate,
)

internal data class BiometricState(
    val supported: Boolean = false,
    val enabled: Boolean = false,
)
