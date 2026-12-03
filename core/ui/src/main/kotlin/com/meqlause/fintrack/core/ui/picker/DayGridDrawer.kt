package com.meqlause.fintrack.core.ui.picker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.meqlause.fintrack.core.designsystem.component.ScreenCard
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.R
import com.meqlause.fintrack.core.ui.UiPreviewCanvas

private const val DAYS_IN_GRID = 28
private const val DAYS_PER_ROW = 7
private val DAY_WEEKS: List<List<Int>> = (1..DAYS_IN_GRID).chunked(DAYS_PER_ROW)

@Composable
fun DayGridDrawer(
    title: String,
    selectedDay: Int?,
    actions: PickerActions<Int>,
    modifier: Modifier = Modifier,
) {
    var picked by remember(selectedDay) { mutableStateOf(selectedDay) }
    val summary =
        picked?.let { stringResource(R.string.picker_day_summary, it) }
            ?: stringResource(R.string.picker_day_empty)
    PickerDrawer(title = title, onClose = actions.onClose, modifier = modifier) {
        PickerSummary(text = summary, modifier = Modifier.padding(bottom = FintrackTheme.spacing.medium))
        DayGridCard(picked = picked, onPick = { picked = it })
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
    picked: Int?,
    onPick: (Int) -> Unit,
) {
    ScreenCard {
        Column(modifier = Modifier.padding(FintrackTheme.spacing.small)) {
            DAY_WEEKS.forEach { week ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    week.forEach { dayNumber ->
                        val description = stringResource(R.string.picker_day_description, dayNumber)
                        CalendarDayCell(
                            mark = DayMark(label = dayNumber.toString(), isPicked = dayNumber == picked),
                            onClick = { onPick(dayNumber) },
                            modifier = Modifier.weight(1f).semantics { contentDescription = description },
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun DayGridDrawerSample() {
    DayGridDrawer(
        title = stringResource(R.string.picker_sample_title_day),
        selectedDay = 10,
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
