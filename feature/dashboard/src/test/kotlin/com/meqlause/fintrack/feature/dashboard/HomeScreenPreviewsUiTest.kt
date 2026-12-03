package com.meqlause.fintrack.feature.dashboard

import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h720dp")
class HomeScreenPreviewsUiTest : HomeComposeTestBase() {
    @Test
    fun givenSuccessPreviewsWhenComposedThenNoErrorIsRaised() {
        composeRule.setContent {
            HomeSuccessLightPreview()
            HomeSuccessDarkPreview()
            HomeHiddenLightPreview()
            HomeEmptyLightPreview()
            HomeEmptyDarkPreview()
        }
        composeRule.waitForIdle()
    }

    @Test
    fun givenDrawerPreviewsWhenComposedThenNoErrorIsRaised() {
        composeRule.setContent {
            HomeSummaryDrawerDarkPreview()
            HomeCategoriesDrawerLightPreview()
            HomeFontScalePreview()
        }
        composeRule.waitForIdle()
    }
}
