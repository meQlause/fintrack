package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.material3.Text
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class NestedSheetTest {
    @get:Rule
    val composeRule = createComposeRule()

    // DOC-08: a drawer opened inside a modal-window sheet (no portal) keeps a single panel and a single handle
    @Test
    fun `given a sheet inside a sheet without a portal when shown then one handle is drawn (DOC-08)`() {
        composeRule.setContent {
            FintrackTheme(darkTheme = false) {
                FintrackBottomSheet {
                    FintrackBottomSheet { Text(text = "Pilih kategori") }
                }
            }
        }

        composeRule.onAllNodesWithTag(SHEET_HANDLE_TAG).assertCountEquals(1)
        composeRule.onAllNodesWithTag(SHEET_PANEL_TAG).assertCountEquals(1)
        composeRule.onNodeWithText("Pilih kategori").assertIsDisplayed()
    }
}
