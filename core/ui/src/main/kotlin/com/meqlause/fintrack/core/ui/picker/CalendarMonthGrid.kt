package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.text.style.TextAlign
import com.meqlause.fintrack.core.designsystem.component.ScreenCard
import com.meqlause.fintrack.core.designsystem.theme.FintrackCalendarSizes
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.R
import java.time.LocalDate
import java.time.YearMonth

private const val DAYS_PER_WEEK = 7

@Composable
fun CalendarMonthGrid(
    month: YearMonth,
    cell: @Composable (date: LocalDate, modifier: Modifier) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        ScreenCard {
            Column(modifier = Modifier.padding(FintrackTheme.spacing.small)) {
                WeekdayHeader()
                monthSlots(month).chunked(DAYS_PER_WEEK).forEach { week ->
                    Row(modifier = Modifier.fillMaxWidth()) {
                        repeat(DAYS_PER_WEEK) { slot ->
                            val slotModifier = Modifier.weight(1f).aspectRatio(FintrackCalendarSizes.tileAspect)
                            val date = week.getOrNull(slot)
                            if (date == null) Column(modifier = slotModifier) {} else cell(date, slotModifier)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WeekdayHeader() {
    val colors = FintrackTheme.colors
    Row(modifier = Modifier.fillMaxWidth()) {
        stringArrayResource(R.array.picker_weekday_names).forEachIndexed { index, name ->
            Text(
                text = name,
                style = FintrackScreenText.label(),
                color = if (index == DAYS_PER_WEEK - 1) colors.semantics.expense else colors.texts.faint,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f).padding(bottom = FintrackTheme.spacing.small),
            )
        }
    }
}
