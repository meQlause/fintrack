package com.meqlause.fintrack.feature.transaction.history

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.picker.CalendarDayCell
import com.meqlause.fintrack.core.ui.picker.CalendarMonthGrid
import com.meqlause.fintrack.core.ui.picker.DayMark
import java.time.LocalDate

// S-05: the days of the picked month on the standard calendar grid; a tap filters the list to that day
@Composable
internal fun HistoryDayCalendar(
    state: HistoryUiState,
    onEvent: (HistoryEvent) -> Unit,
) {
    CalendarMonthGrid(
        month = state.month,
        modifier = Modifier.padding(top = FintrackTheme.spacing.large),
        cell = { date, slot ->
            CalendarDayCell(
                mark =
                    DayMark(
                        label = date.dayOfMonth.toString(),
                        isToday = date == state.today,
                        isPicked = state.filter.dayOfMonth == date.dayOfMonth,
                        isDisabled = state.isAfterToday(date),
                    ),
                onClick = { onEvent(HistoryEvent.DayPicked(date.dayOfMonth)) },
                modifier = slot,
                extra = { if (date in state.activeDays) DataDot() },
            )
        },
    )
}

private fun HistoryUiState.isAfterToday(date: LocalDate): Boolean = today?.let { date > it } ?: false
