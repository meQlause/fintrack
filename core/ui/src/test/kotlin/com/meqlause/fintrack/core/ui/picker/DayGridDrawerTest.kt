package com.meqlause.fintrack.core.ui.picker

import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import assertk.assertThat
import assertk.assertions.containsExactly
import assertk.assertions.isEmpty
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class DayGridDrawerTest {
    @get:Rule
    val composeRule = createComposeRule()
    private val saved = mutableListOf<Int>()

    private fun show(selected: Int?) {
        composeRule.setContent {
            FintrackTheme(darkTheme = false) {
                DayGridDrawer(
                    title = "Tanggal",
                    selectedDay = selected,
                    actions = PickerActions(onPick = { saved += it }, onClose = {}),
                )
            }
        }
    }

    @Test
    fun `given a tapped day when Simpan is pressed then that day is saved (DOC-08)`() {
        show(selected = 10)
        composeRule.onNodeWithContentDescription("Tanggal 15").performClick()
        composeRule.onNodeWithText("Setiap tanggal 15").assertExists()
        assertThat(saved).isEmpty()
        composeRule.onNodeWithText("Simpan").performScrollTo().performClick()
        assertThat(saved).containsExactly(15)
    }

    @Test
    fun `given no selected day when rendered then Simpan is disabled (DOC-08)`() {
        show(selected = null)
        composeRule.onNodeWithText("Simpan").assertIsNotEnabled()
    }
}
