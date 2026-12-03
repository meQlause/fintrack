package com.meqlause.fintrack.feature.transaction.history

import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h720dp")
class HistoryScreenUiTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun givenSampleListWhenRowTappedThenItsTransactionIdIsReported() {
        val opened = mutableListOf<Long>()
        composeRule.setContent {
            FintrackTheme(darkTheme = false) {
                HistoryScreen(
                    state = sampleHistoryState(),
                    onEvent = {},
                    links = HistoryLinks(onOpenTransaction = { opened += it }, onAdd = {}),
                )
            }
        }
        composeRule.onNodeWithText("Makan siang").performClick()
        assertEquals(listOf(1L), opened)
    }

    @Test
    fun givenSampleListWhenRenderedThenDayHeaderAndTransferTabAreShown() {
        composeRule.setContent {
            FintrackTheme(darkTheme = false) {
                HistoryScreen(
                    state = sampleHistoryState(),
                    onEvent = {},
                    links = HistoryLinks(onOpenTransaction = {}, onAdd = {}),
                )
            }
        }
        composeRule.onNodeWithText("Hari ini").performClick()
        composeRule
            .onAllNodes(hasText("Transfer") and SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Tab))
            .onFirst()
            .performClick()
    }
}
