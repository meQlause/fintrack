package com.meqlause.fintrack.feature.transaction.history

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.PickerDrawer
import com.meqlause.fintrack.core.designsystem.component.ScreenPrimaryButton
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.picker.PickerStepper
import com.meqlause.fintrack.core.ui.picker.StepLabels
import com.meqlause.fintrack.feature.transaction.R

// BR-010, FR-036, S-05: the period picker, a year row, the month tiles, the day grid and "Semua tanggal"
@Composable
internal fun HistoryMonthPicker(
    state: HistoryUiState,
    onEvent: (HistoryEvent) -> Unit,
) {
    val monthName = stringArrayResource(R.array.history_month_names)[state.month.monthValue - 1]
    PickerDrawer(
        title = stringResource(R.string.history_month_picker_title),
        onClose = { onEvent(HistoryEvent.SheetDismissed) },
    ) {
        PickerStepper(
            labels = yearLabels(state.pickerYear),
            canAdvance = state.today?.let { state.pickerYear < it.year } ?: true,
            onShift = { onEvent(HistoryEvent.YearShifted(it)) },
        )
        HistoryMonthTiles(state = state, onEvent = onEvent)
        HistoryDayCalendar(state = state, onEvent = onEvent)
        ScreenPrimaryButton(
            text = stringResource(R.string.history_all_days, monthName, state.month.year),
            onClick = { onEvent(HistoryEvent.AllDaysPicked) },
            modifier = Modifier.padding(top = FintrackTheme.spacing.large),
        )
    }
}

@Composable
private fun yearLabels(year: Int) =
    StepLabels(
        current = year.toString(),
        previous = stringResource(R.string.history_year_previous),
        next = stringResource(R.string.history_year_next),
    )
