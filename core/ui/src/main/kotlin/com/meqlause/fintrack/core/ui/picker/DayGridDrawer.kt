package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import com.meqlause.fintrack.core.designsystem.component.PickerDrawer
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.R
import com.meqlause.fintrack.core.ui.UiPreviewCanvas
import java.time.LocalDate
import java.time.YearMonth

private const val LAST_PICKABLE_DAY = 28

@Composable
fun DayGridDrawer(
    spec: DayGridSpec,
    actions: PickerActions<Int>,
    modifier: Modifier = Modifier,
) {
    var picked by remember(spec.selectedDay) { mutableStateOf(spec.selectedDay) }
    val month = YearMonth.from(spec.today)
    val summary =
        picked?.let { stringResource(R.string.picker_day_summary, it, weekdayName(month, it)) }
            ?: stringResource(R.string.picker_day_empty)
    PickerDrawer(title = spec.title, onClose = actions.onClose, modifier = modifier) {
        PickerSummary(text = summary, modifier = Modifier.padding(bottom = FintrackTheme.spacing.medium))
        Text(
            text = monthTitle(month),
            style = FintrackScreenText.style(size = 14f, weight = 600),
            color = FintrackTheme.colors.texts.onSurface,
            modifier = Modifier.padding(bottom = FintrackTheme.spacing.small),
        )
        DayGridCard(month = month, today = spec.today, picked = picked, onPick = { picked = it })
        Text(
            text = stringResource(R.string.picker_day_note),
            style = FintrackScreenText.label(),
            color = FintrackTheme.colors.texts.faint,
            modifier = Modifier.padding(top = FintrackTheme.spacing.medium),
        )
        PickerSaveButton(enabled = picked != null, onClick = { picked?.let(actions.onPick) })
    }
}

@Composable
private fun DayGridCard(
    month: YearMonth,
    today: LocalDate,
    picked: Int?,
    onPick: (Int) -> Unit,
) {
    CalendarMonthGrid(
        month = month,
        cell = { date, slot ->
            val number = date.dayOfMonth
            val description = stringResource(R.string.picker_day_description, number)
            CalendarDayCell(
                mark =
                    DayMark(
                        label = number.toString(),
                        isToday = date == today,
                        isPicked = number == picked,
                        isDisabled = number > LAST_PICKABLE_DAY,
                        isSunday = date.isSunday(),
                    ),
                onClick = { onPick(number) },
                modifier = slot.semantics { contentDescription = description },
            )
        },
    )
}

@Composable
internal fun DayGridDrawerSample() {
    DayGridDrawer(
        spec =
            DayGridSpec(
                title = stringResource(R.string.picker_sample_title_day),
                selectedDay = 10,
                today = LocalDate.parse("2026-12-03"),
            ),
        actions = PickerActions(onPick = {}, onClose = {}),
    )
}

@Preview(name = "DayGridDrawer light", showBackground = true)
@Composable
internal fun DayGridDrawerLightPreview() {
    UiPreviewCanvas(darkTheme = false) { DayGridDrawerSample() }
}

@Preview(name = "DayGridDrawer dark", showBackground = true)
@Composable
internal fun DayGridDrawerDarkPreview() {
    UiPreviewCanvas(darkTheme = true) { DayGridDrawerSample() }
}
