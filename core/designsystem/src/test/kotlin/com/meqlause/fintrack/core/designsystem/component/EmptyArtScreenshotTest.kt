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
class EmptyArtScreenshotTest {
    @get:Rule
    val composeRule = createComposeRule()

    // DOC-08: all empty-state illustrations in light theme
    @Test
    fun `given light theme when rendered then the art gallery matches the reference (DOC-08)`() {
        composeRule.setContent { EmptyArtGalleryLightPreview() }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/EmptyArt_light.png")
    }

    // DOC-08: all empty-state illustrations in dark theme
    @Test
    fun `given dark theme when rendered then the art gallery matches the reference (DOC-08)`() {
        composeRule.setContent { EmptyArtGalleryDarkPreview() }
        composeRule.onRoot().captureRoboImage("src/test/screenshots/EmptyArt_dark.png")
    }
}
