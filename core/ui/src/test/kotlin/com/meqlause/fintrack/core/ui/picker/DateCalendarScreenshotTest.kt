package com.meqlause.fintrack.core.ui.picker

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h720dp")
class DateCalendarScreenshotTest {
    @get:Rule
    val composeRule = createComposeRule()

    // DOC-08: one picked date in light theme
    @Test
    fun `given light theme when rendered then the date calendar matches the reference (DOC-08)`() {
        composeRule.setContent { DateCalendarLightPreview() }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/DateCalendar_light.png")
    }

    // DOC-08: one picked date in dark theme
    @Test
    fun `given dark theme when rendered then the date calendar matches the reference (DOC-08)`() {
        composeRule.setContent { DateCalendarDarkPreview() }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/DateCalendar_dark.png")
    }

    // FR-113: a range with its ends picked and the days between shaded
    @Test
    fun `given a range when rendered then the calendar matches the reference (FR-113)`() {
        composeRule.setContent { DateCalendarRangePreview() }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/DateCalendar_range.png")
    }
}
