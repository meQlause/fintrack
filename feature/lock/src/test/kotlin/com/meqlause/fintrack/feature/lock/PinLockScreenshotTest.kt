package com.meqlause.fintrack.feature.lock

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
class PinLockScreenshotTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `given lock screen in light theme when rendered then it matches the reference (FR-100)`() {
        composeRule.setContent { LockLightPreview() }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/PinLock_light.png")
    }

    @Test
    fun `given lock screen in dark theme when rendered then it matches the reference (FR-100)`() {
        composeRule.setContent { LockDarkPreview() }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/PinLock_dark.png")
    }

    @Test
    fun `given pin setup in light theme when rendered then it matches the reference (FR-100)`() {
        composeRule.setContent { PinSetupPreviewScreen(darkTheme = false) }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/PinSetup_light.png")
    }
}
