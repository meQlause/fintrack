package com.meqlause.fintrack.core.ui.picker

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.meqlause.fintrack.core.ui.R
import com.meqlause.fintrack.core.ui.UiPreviewCanvas
import java.time.LocalDate

private val SAMPLE_TODAY: LocalDate = LocalDate.parse("2026-11-22")

@Composable
private fun DateCalendarSample(spec: CalendarSpec) {
    DateCalendarDrawer(
        spec = spec,
        actions = PickerActions(onPick = {}, onClose = {}),
    )
}

// DOC-08: a single picked date, light and dark
@Preview(name = "DateCalendarDrawer light", showBackground = true)
@Composable
internal fun DateCalendarLightPreview() {
    UiPreviewCanvas(darkTheme = false) {
        DateCalendarSample(
            CalendarSpec(title = sampleTitle(), today = SAMPLE_TODAY, first = LocalDate.parse("2026-11-10")),
        )
    }
}

@Preview(name = "DateCalendarDrawer dark", showBackground = true)
@Composable
internal fun DateCalendarDarkPreview() {
    UiPreviewCanvas(darkTheme = true) {
        DateCalendarSample(
            CalendarSpec(title = sampleTitle(), today = SAMPLE_TODAY, first = LocalDate.parse("2026-11-10")),
        )
    }
}

// DOC-08, FR-113: a range with its two ends dark and the days between lighter
@Preview(name = "DateCalendarDrawer range", showBackground = true)
@Composable
internal fun DateCalendarRangePreview() {
    UiPreviewCanvas(darkTheme = false) {
        DateCalendarSample(
            CalendarSpec(
                title = sampleTitle(),
                today = SAMPLE_TODAY,
                first = LocalDate.parse("2026-11-03"),
                last = LocalDate.parse("2026-11-17"),
            ),
        )
    }
}

@Composable
private fun sampleTitle(): String = stringResource(R.string.picker_sample_title_date)
