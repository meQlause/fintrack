package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.PickerDrawer
import com.meqlause.fintrack.core.ui.R
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

private val MONTH_TITLE: DateTimeFormatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.forLanguageTag("id"))

// DOC-08: the title and what the calendar highlights; one picked date has first == last, a range shades between
data class CalendarSpec(
    val title: String,
    val today: LocalDate,
    val first: LocalDate?,
    val last: LocalDate? = first,
)

// DOC-08: the standard date picker, a month with chevrons, Sen to Min, the day grid and a ring on today
@Composable
fun DateCalendarDrawer(
    spec: CalendarSpec,
    actions: PickerActions<LocalDate>,
    modifier: Modifier = Modifier,
    footer: @Composable ColumnScope.() -> Unit = {},
) {
    var month by remember { mutableStateOf(YearMonth.from(spec.first ?: spec.today)) }
    PickerDrawer(title = spec.title, onClose = actions.onClose, modifier = modifier) {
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
                CalendarDayCell(spec.markOf(date), onClick = { actions.onPick(date) }, modifier = slot)
            },
        )
        footer()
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
