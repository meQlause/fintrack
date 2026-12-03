package com.meqlause.fintrack.feature.dashboard

import android.content.Context
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.test.core.app.ApplicationProvider
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import org.junit.Rule

abstract class HomeComposeTestBase {
    @get:Rule
    val composeRule = createComposeRule()

    internal fun setHome(
        state: HomeUiState,
        callbacks: HomeCallbacks = HomeCallbacks(),
        darkTheme: Boolean = false,
    ) {
        composeRule.setContent {
            FintrackTheme(darkTheme = darkTheme) {
                HomeScreen(state = state, callbacks = callbacks)
            }
        }
    }

    protected fun label(resId: Int): String = ApplicationProvider.getApplicationContext<Context>().getString(resId)

    protected fun assertAbsent(text: String) {
        composeRule.onAllNodesWithText(text).assertCountEquals(0)
    }
}
