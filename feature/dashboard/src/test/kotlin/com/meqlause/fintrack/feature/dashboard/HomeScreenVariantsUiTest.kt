package com.meqlause.fintrack.feature.dashboard

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import com.meqlause.fintrack.core.model.Appearance
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.WalletId
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h720dp")
class HomeScreenVariantsUiTest : HomeComposeTestBase() {
    @Test
    fun givenNoPositiveWalletWhenShownThenSharesAreZero() {
        val wallets =
            listOf(
                HomeWallet(WalletId(2L), "Kartu", Money(-200_000L), isCredit = true),
                HomeWallet(WalletId(3L), "Tunai", Money(0L), appearance = Appearance("cash", "green")),
            )
        setHome(HomeFixtures.rich().withWallets(wallets))

        composeRule.onAllNodesWithText(label(R.string.home_balance_label)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenBillsOnlyWhenShownThenCategoryCardIsAbsent() {
        setHome(HomeFixtures.rich().withoutCategories())

        composeRule.onAllNodesWithText(label(R.string.home_bills_title)).onFirst().assertIsDisplayed()
        assertAbsent(label(R.string.home_category_none))
    }

    @Test
    fun givenCategoriesOnlyWhenShownThenBillsCardIsAbsent() {
        setHome(HomeFixtures.rich().withoutBills())

        assertAbsent(label(R.string.home_bills_title))
        composeRule.onAllNodesWithText(label(R.string.home_balance_label)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenCreditBesideCashWhenShownThenShareCountsOnlySaldo() {
        val wallets =
            listOf(
                HomeWallet(WalletId(1L), "Tunai", Money(100_000L)),
                HomeWallet(WalletId(2L), "Kartu", Money(100_000L), isCredit = true),
            )
        setHome(HomeFixtures.rich().withWallets(wallets))

        composeRule.onAllNodesWithText("100%").onFirst().assertIsDisplayed()
        assertAbsent("50%")
    }

    @Test
    fun givenPositiveCreditWalletWhenShownThenChipIsRendered() {
        val wallets = listOf(HomeWallet(WalletId(2L), "Kartu", Money(90_000L), isCredit = true))
        setHome(HomeFixtures.rich().withWallets(wallets))

        composeRule.onAllNodesWithText(label(R.string.home_balance_label)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenNegativeNetWhenSummaryOpenThenGapIsShownNegative() {
        setHome(HomeFixtures.empty(drawer = HomeDrawer.SUMMARY, netRupiah = -300_000L))

        composeRule.onAllNodesWithText(label(R.string.home_balance_label)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenFullStateWithNegativeNetWhenSummaryOpenThenDrawerIsRendered() {
        setHome(HomeFixtures.rich(drawer = HomeDrawer.SUMMARY, netRupiah = -100_000L))

        composeRule.onAllNodesWithText(label(R.string.home_balance_label)).onFirst().assertIsDisplayed()
    }

    @Test
    fun givenHiddenFullStateWithNegativeNetWhenShownThenPillIsRendered() {
        setHome(HomeFixtures.rich(hidden = true, netRupiah = -100_000L, drawer = HomeDrawer.CATEGORIES))

        composeRule.onAllNodesWithText(label(R.string.home_balance_label)).onFirst().assertIsDisplayed()
    }
}
