package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.PickerDrawer
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.R
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

private val FULL_DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("EEEE, d MMM yyyy", Locale.forLanguageTag("id"))
private val DAY_MONTH: DateTimeFormatter = DateTimeFormatter.ofPattern("d MMM", Locale.forLanguageTag("id"))
private val DAY_MONTH_YEAR: DateTimeFormatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.forLanguageTag("id"))
private val MONTH_TITLE: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.forLanguageTag("id"))

@Composable
fun DateCalendarDrawer(
    spec: CalendarSpec,
    actions: CalendarActions,
    modifier: Modifier = Modifier,
    footer: @Composable ColumnScope.() -> Unit = {},
) {
    var month by remember { mutableStateOf(YearMonth.from(spec.first ?: spec.today)) }
    PickerDrawer(title = spec.title, onClose = actions.onClose, modifier = modifier) {
        PickerSummary(text = summaryOf(spec), modifier = Modifier.padding(bottom = FintrackTheme.spacing.small))
        PickerStepper(
            labels = monthLabels(month),
            canAdvance = true,
            onShift = { month = month.plusMonths(it.toLong()) },
        )
        CalendarMonthGrid(
            month = month,
            cell = {
                date,
                slot,
                ->
                CalendarDayCell(spec.markOf(date), onClick = { actions.onTap(date) }, modifier = slot)
            },
        )
        footer()
        PickerSaveButton(enabled = spec.canSave, onClick = actions.onSave)
    }
}

private fun CalendarSpec.markOf(date: LocalDate): DayMark {
    val between = first != null && last != null && date > first && date < last
    return DayMark(
        label = date.dayOfMonth.toString(),
        isToday = date == today,
        isPicked = date == first || date == last,
        isRanged = between,
    )
}

@Composable
private fun monthLabels(month: YearMonth) =
    StepLabels(
        current = month.format(MONTH_TITLE).replaceFirstChar { it.uppercase() },
        previous = stringResource(R.string.picker_month_previous),
        next = stringResource(R.string.picker_month_next),
    )

@Composable
private fun summaryOf(spec: CalendarSpec): String {
    val first = spec.first
    val last = spec.last ?: first
    return when {
        spec.summary != null -> spec.summary
        first == null || last == null -> stringResource(R.string.picker_date_empty)
        first == last -> first.format(FULL_DATE)
        else -> first.format(DAY_MONTH) + " \u2013 " + last.format(DAY_MONTH_YEAR)
    }
}
