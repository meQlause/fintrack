package com.meqlause.fintrack.feature.dashboard

import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h720dp-night")
class HomeHeaderThemeUiTest : HomeComposeTestBase() {
    @Test
    fun givenNightDeviceWithLightAppThemeWhenThemeTappedThenCallbackReportsLight() {
        var reported: Boolean? = null
        val callbacks = HomeCallbacks(screen = HomeCallbacks.Screen(onToggleTheme = { reported = it }))
        setHome(HomeFixtures.rich(), callbacks, darkTheme = false)

        composeRule.onNodeWithContentDescription(label(R.string.home_theme_description)).performClick()

        assertEquals(false, reported)
    }

    @Test
    fun givenDarkAppThemeWhenThemeTappedThenCallbackReportsDark() {
        var reported: Boolean? = null
        val callbacks = HomeCallbacks(screen = HomeCallbacks.Screen(onToggleTheme = { reported = it }))
        setHome(HomeFixtures.rich(), callbacks, darkTheme = true)

        composeRule.onNodeWithContentDescription(label(R.string.home_theme_description)).performClick()

        assertEquals(true, reported)
    }
}
