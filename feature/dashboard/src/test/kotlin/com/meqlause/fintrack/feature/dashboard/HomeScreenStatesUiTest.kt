package com.meqlause.fintrack.feature.dashboard

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import com.meqlause.fintrack.core.ui.R as UiR

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h720dp")
class HomeScreenStatesUiTest : HomeComposeTestBase() {
    @Test
    fun givenLoadingWhenShownThenHeroIsNotRendered() {
        setHome(HomeFixtures.loading())

        assertAbsent(label(R.string.home_balance_label))
    }

    @Test
    fun givenRichStateWhenShownThenHeroAndCardsAreRendered() {
        setHome(HomeFixtures.rich())

        composeRule.onNodeWithText(label(R.string.home_balance_label)).assertIsDisplayed()
        composeRule.onNodeWithText(label(R.string.home_bills_title)).assertIsDisplayed()
    }

    @Test
    fun givenHiddenWhenShownThenEyeOffersToShowAmounts() {
        setHome(HomeFixtures.rich(hidden = true))

        composeRule.onNodeWithContentDescription(label(R.string.home_show_amounts)).assertIsDisplayed()
    }

    @Test
    fun givenDarkThemeWhenShownThenBlocksAreRendered() {
        setHome(HomeFixtures.rich(), darkTheme = true)

        composeRule.onNodeWithText(label(R.string.home_balance_label)).assertIsDisplayed()
    }

    @Test
    fun givenEmptyStateWhenShownThenCardsAreNotRendered() {
        setHome(HomeFixtures.empty())

        assertAbsent(label(R.string.home_bills_title))
    }

    @Test
    fun givenNegativeNetAndHiddenWhenShownThenPillIsRendered() {
        setHome(HomeFixtures.empty(hidden = true, netRupiah = -500_000L))

        composeRule.onNodeWithContentDescription(label(R.string.home_summary_open)).assertIsDisplayed()
    }

    @Test
    fun givenRemovedShortcutWhenShownThenUndoStripIsRendered() {
        setHome(HomeFixtures.rich(drawer = HomeDrawer.SHORTCUTS).withRemoved(HomeFixtures.quickEntry()))

        composeRule.onAllNodesWithText(label(UiR.string.shortcut_deleted)).assertCountEquals(1)
    }

    @Test
    fun givenPendingInboxWhenShownThenBannerIsRendered() {
        setHome(HomeFixtures.rich(inboxCount = 2))

        composeRule.onNodeWithContentDescription(label(R.string.home_inbox_description)).assertIsDisplayed()
    }
}
