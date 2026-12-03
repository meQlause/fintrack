package com.meqlause.fintrack.core.designsystem.component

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
class FintrackButtonScreenshotTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `given light theme when rendered then the button matches the reference (DOC-08)`() {
        composeRule.setContent { FintrackButtonLightPreview() }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/FintrackButton_light.png")
    }

    @Test
    fun `given dark theme when rendered then the button matches the reference (DOC-08)`() {
        composeRule.setContent { FintrackButtonDarkPreview() }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/FintrackButton_dark.png")
    }
}
