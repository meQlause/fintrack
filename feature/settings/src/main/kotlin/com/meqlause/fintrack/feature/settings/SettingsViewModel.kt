package com.meqlause.fintrack.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meqlause.fintrack.core.domain.repository.SettingsRepository
import com.meqlause.fintrack.core.domain.security.BiometricAvailability
import com.meqlause.fintrack.core.domain.usecase.SetBiometricUseCase
import com.meqlause.fintrack.core.model.Preferences
import com.meqlause.fintrack.core.model.Security
import com.meqlause.fintrack.core.model.ThemeMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

private const val STOP_TIMEOUT_MS = 5_000L

// FR-100, FR-101, FR-104, FR-120, FR-121: drives S-12; every change is written through the settings repository
@HiltViewModel
internal class SettingsViewModel
    @Inject
    constructor(
        private val settings: SettingsRepository,
        private val biometricAvailability: BiometricAvailability,
        private val setBiometric: SetBiometricUseCase,
        private val clock: Clock,
    ) : ViewModel() {
        private val sheet = MutableStateFlow<SettingsSheet?>(null)

        val state: StateFlow<SettingsUiState> =
            combine(settings.observe(), sheet) { stored, open ->
                SettingsUiState(
                    themeMode = stored.preferences.themeMode,
                    period = PeriodPick(stored.preferences.periodStartDay, LocalDate.now(clock)),
                    pinEnabled = stored.security.pinLock.pinHash != null,
                    biometric =
                        BiometricState(
                            supported = biometricAvailability.isSupported(),
                            enabled = stored.security.biometricEnabled,
                        ),
                    hideFromRecents = stored.security.hideFromRecents,
                    sheet = open,
                )
            }.stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                SettingsUiState(PeriodPick(today = LocalDate.now(clock))),
            )

        fun openSheet(target: SettingsSheet) {
            sheet.value = target
        }

        fun dismissSheet() {
            sheet.value = null
        }

        fun pickThemeMode(mode: ThemeMode) {
            sheet.value = null
            updatePreferences { it.copy(themeMode = mode) }
        }

        fun pickPeriodStartDay(dayOfMonth: Int) {
            sheet.value = null
            updatePreferences { it.copy(periodStartDay = dayOfMonth) }
        }

        fun toggleBiometric(enabled: Boolean) {
            viewModelScope.launch { setBiometric(enabled) }
        }

        fun toggleHideFromRecents(hide: Boolean) {
            updateSecurity { it.copy(hideFromRecents = hide) }
        }

        private fun updatePreferences(transform: (Preferences) -> Preferences) {
            viewModelScope.launch {
                settings.update { stored -> stored.copy(preferences = transform(stored.preferences)) }
            }
        }

        private fun updateSecurity(transform: (Security) -> Security) {
            viewModelScope.launch {
                settings.update { stored -> stored.copy(security = transform(stored.security)) }
            }
        }
    }
