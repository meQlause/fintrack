package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.text.style.TextAlign
import com.meqlause.fintrack.core.designsystem.theme.FintrackCalendarSizes
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.R
import java.time.LocalDate
import java.time.YearMonth

private const val DAYS_PER_WEEK = 7

// DOC-08: the Sen to Min header and the days of [month] in week rows; [cell] draws one day in its slot
@Composable
fun CalendarMonthGrid(
    month: YearMonth,
    cell: @Composable (date: LocalDate, modifier: Modifier) -> Unit,
    modifier: Modifier = Modifier,
) {
    val leading = month.atDay(1).dayOfWeek.value - 1
    val slots: List<LocalDate?> = List(leading) { null } + (1..month.lengthOfMonth()).map { month.atDay(it) }
    Column(modifier = modifier) {
        WeekdayHeader()
        slots.chunked(DAYS_PER_WEEK).forEach { week ->
            Row(modifier = Modifier.fillMaxWidth()) {
                repeat(DAYS_PER_WEEK) { slot ->
                    val slotModifier = Modifier.weight(1f).height(FintrackCalendarSizes.dayCell)
                    val date = week.getOrNull(slot)
                    if (date == null) Column(modifier = slotModifier) {} else cell(date, slotModifier)
                }
            }
        }
    }
}

// DOC-08: the Sen to Min row above a day grid
@Composable
private fun WeekdayHeader() {
    Row(modifier = Modifier.fillMaxWidth()) {
        stringArrayResource(R.array.picker_weekday_names).forEach { name ->
            Text(
                text = name,
                style = FintrackScreenText.label(),
                color = FintrackTheme.colors.texts.faint,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f).padding(bottom = FintrackTheme.spacing.small),
            )
        }
    }
}
