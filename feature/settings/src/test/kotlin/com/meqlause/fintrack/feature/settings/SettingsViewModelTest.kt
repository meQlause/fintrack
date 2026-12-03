package com.meqlause.fintrack.feature.settings

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isNull
import assertk.assertions.isTrue
import com.meqlause.fintrack.core.domain.repository.SettingsRepository
import com.meqlause.fintrack.core.domain.usecase.SetBiometricUseCase
import com.meqlause.fintrack.core.model.ThemeMode
import com.meqlause.fintrack.core.testing.repository.FakeSettingsRepository
import com.meqlause.fintrack.core.testing.security.FakeBiometricAvailability
import com.meqlause.fintrack.core.testing.time.FakeClock
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import java.time.Instant

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val clock = FakeClock(Instant.parse("2026-12-03T00:00:00Z"))

    private fun viewModelWith(repository: SettingsRepository) =
        SettingsViewModel(repository, FakeBiometricAvailability(), SetBiometricUseCase(repository), clock)

    @Before
    fun setMainDispatcher() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun resetMainDispatcher() {
        Dispatchers.resetMain()
    }

    @Test
    fun givenNothingStoredWhenScreenOpensThenDefaultsAreShown() =
        runTest(dispatcher) {
            val viewModel = viewModelWith(FakeSettingsRepository())
            val collector = backgroundScope.launch { viewModel.state.collect {} }
            advanceUntilIdle()

            assertThat(viewModel.state.value.themeMode).isEqualTo(ThemeMode.SYSTEM)
            assertThat(viewModel.state.value.periodStartDay).isEqualTo(1)
            collector.cancel()
        }

    @Test
    fun givenThemePickedWhenSavedThenSettingIsStoredAndDrawerCloses() =
        runTest(dispatcher) {
            val repository = FakeSettingsRepository()
            val viewModel = viewModelWith(repository)
            val collector = backgroundScope.launch { viewModel.state.collect {} }
            viewModel.openSheet(SettingsSheet.PERIOD_DAY)

            viewModel.pickThemeMode(ThemeMode.DARK)
            advanceUntilIdle()

            assertThat(
                repository
                    .observe()
                    .first()
                    .preferences.themeMode,
            ).isEqualTo(ThemeMode.DARK)
            assertThat(viewModel.state.value.sheet).isNull()
            collector.cancel()
        }

    @Test
    fun givenPeriodDayPickedWhenSavedThenSettingIsStored() =
        runTest(dispatcher) {
            val repository = FakeSettingsRepository()
            val viewModel = viewModelWith(repository)
            val collector = backgroundScope.launch { viewModel.state.collect {} }

            viewModel.pickPeriodStartDay(25)
            advanceUntilIdle()

            assertThat(
                repository
                    .observe()
                    .first()
                    .preferences.periodStartDay,
            ).isEqualTo(25)
            collector.cancel()
        }

    @Test
    fun givenDrawerOpenWhenDismissedThenNothingIsChanged() =
        runTest(dispatcher) {
            val repository = FakeSettingsRepository()
            val viewModel = viewModelWith(repository)
            val collector = backgroundScope.launch { viewModel.state.collect {} }
            viewModel.openSheet(SettingsSheet.PERIOD_DAY)

            viewModel.dismissSheet()
            advanceUntilIdle()

            assertThat(
                repository
                    .observe()
                    .first()
                    .preferences.periodStartDay,
            ).isEqualTo(1)
            assertThat(viewModel.state.value.sheet).isNull()
            collector.cancel()
        }

    @Test
    fun givenNoPinWhenBiometricSwitchedOnThenItStaysOff() =
        runTest(dispatcher) {
            val repository = FakeSettingsRepository()
            val viewModel = viewModelWith(repository)
            val collector = backgroundScope.launch { viewModel.state.collect {} }
            viewModel.toggleBiometric(true)
            advanceUntilIdle()

            assertThat(
                repository
                    .observe()
                    .first()
                    .security.biometricEnabled,
            ).isFalse()
            collector.cancel()
        }

    @Test
    fun givenRecentsSwitchedOnWhenStateIsReadThenItIsShown() =
        runTest(dispatcher) {
            val viewModel = viewModelWith(FakeSettingsRepository())
            val collector = backgroundScope.launch { viewModel.state.collect {} }
            viewModel.toggleHideFromRecents(true)
            advanceUntilIdle()

            assertThat(viewModel.state.value.hideFromRecents).isTrue()
            collector.cancel()
        }
}
