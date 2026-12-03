package com.meqlause.fintrack.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.model.ThemeMode
import com.meqlause.fintrack.core.ui.picker.DayGridDrawer
import com.meqlause.fintrack.core.ui.picker.DayGridSpec
import com.meqlause.fintrack.core.ui.picker.PickerActions

@Composable
internal fun SettingsSheetHost(
    state: SettingsUiState,
    callbacks: SettingsCallbacks,
) {
    when (state.sheet) {
        SettingsSheet.PERIOD_DAY -> {
            DayGridDrawer(
                spec =
                    DayGridSpec(
                        stringResource(R.string.settings_period_sheet_title),
                        state.periodStartDay,
                        state.today,
                    ),
                actions =
                    PickerActions(
                        onPick = callbacks.preferences.onPickPeriodStartDay,
                        onClose = callbacks.preferences.onDismissSheet,
                    ),
            )
        }

        null -> {
            Unit
        }
    }
}

@Composable
internal fun themeLabel(mode: ThemeMode): String =
    when (mode) {
        ThemeMode.SYSTEM -> stringResource(R.string.settings_theme_system)
        ThemeMode.LIGHT -> stringResource(R.string.settings_theme_light)
        ThemeMode.DARK -> stringResource(R.string.settings_theme_dark)
    }
