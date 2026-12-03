package com.meqlause.fintrack.feature.dashboard

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onLast
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import assertk.assertThat
import assertk.assertions.containsExactly
import assertk.assertions.isEqualTo
import com.meqlause.fintrack.core.model.QuickEntryId
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import com.meqlause.fintrack.core.ui.R as UiR

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h720dp")
class HomeScreenDrawersUiTest : HomeComposeTestBase() {
    @Test
    fun givenSummaryDrawerWhenShownThenItsTitleIsDisplayed() {
        setHome(HomeFixtures.rich(drawer = HomeDrawer.SUMMARY))

        composeRule.onAllNodesWithText(label(R.string.home_summary_title)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenNegativeSummaryWhenHiddenThenItsTitleIsDisplayed() {
        setHome(HomeFixtures.empty(hidden = true, drawer = HomeDrawer.SUMMARY, netRupiah = -300_000L))

        composeRule.onAllNodesWithText(label(R.string.home_summary_title)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenNegativeSummaryWhenShownThenItsTitleIsDisplayed() {
        setHome(HomeFixtures.rich(drawer = HomeDrawer.SUMMARY, netRupiah = -100_000L))

        composeRule.onAllNodesWithText(label(R.string.home_summary_title)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenCategoriesDrawerWhenHiddenThenItsTitleIsDisplayed() {
        setHome(HomeFixtures.rich(drawer = HomeDrawer.CATEGORIES, hidden = true))

        composeRule.onAllNodesWithText(label(R.string.home_categories_title)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenCategoriesDrawerWhenEmptyThenItsTitleIsDisplayed() {
        setHome(HomeFixtures.empty(drawer = HomeDrawer.CATEGORIES))

        composeRule.onAllNodesWithText(label(R.string.home_categories_title)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenShortcutDrawerWithUndoWhenShownThenItsTitleIsDisplayed() {
        setHome(HomeFixtures.rich(drawer = HomeDrawer.SHORTCUTS).withRemoved(HomeFixtures.quickEntry()))

        composeRule.onAllNodesWithText(label(UiR.string.shortcut_manage_title)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenShortcutDrawerWhenEmptyThenItsTitleIsDisplayed() {
        setHome(HomeFixtures.empty(drawer = HomeDrawer.SHORTCUTS))

        composeRule.onAllNodesWithText(label(UiR.string.shortcut_manage_title)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenQuickEntryRowWhenNewTileIsTappedThenTheShortcutFormIsRequested() {
        var requested = 0
        setHome(
            HomeFixtures.rich(),
            HomeCallbacks(entry = HomeEntryLinks(onNewShortcut = { requested += 1 })),
        )

        composeRule.onNodeWithText(label(R.string.home_quick_add)).performClick()

        assertThat(requested).isEqualTo(1)
    }

    @Test
    fun givenShortcutDrawerWhenNewAndRowAreTappedThenTheFormOpensForNewAndForThatShortcut() {
        var created = 0
        val edited = mutableListOf<QuickEntryId>()
        val links = HomeEntryLinks(onNewShortcut = { created += 1 }, onEditShortcut = { edited += it })
        setHome(HomeFixtures.rich(drawer = HomeDrawer.SHORTCUTS), HomeCallbacks(entry = links))

        composeRule.onNodeWithText(label(UiR.string.shortcut_new)).performClick()
        composeRule.onAllNodesWithText("Kopi").onLast().performClick()

        assertThat(created).isEqualTo(1)
        assertThat(edited).containsExactly(QuickEntryId(1L))
    }
}
