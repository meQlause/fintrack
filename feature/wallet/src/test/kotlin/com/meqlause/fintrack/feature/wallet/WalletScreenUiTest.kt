package com.meqlause.fintrack.feature.wallet

import android.content.Context
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.time.LocalDate

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w390dp-h844dp")
class WalletScreenUiTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun givenEmptyStateWhenAddTappedThenAddCallbackFires() {
        var added = false
        composeRule.setContent {
            WalletScreen(
                state =
                    WalletUiState.Empty(
                        WalletSheet(editor = null, picker = null, today = LocalDate.parse("2026-12-03")),
                    ),
                callbacks = WalletCallbacks(list = WalletCallbacks.ListLinks(onAdd = { added = true })),
            )
        }

        val label = ApplicationProvider.getApplicationContext<Context>().getString(R.string.wallet_add)
        composeRule.onNodeWithText(label).performClick()

        assertTrue(added)
    }
}
