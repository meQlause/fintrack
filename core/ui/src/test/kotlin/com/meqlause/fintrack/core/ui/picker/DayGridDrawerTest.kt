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
import java.time.LocalDate

@RunWith(RobolectricTestRunner::class)
class DayGridDrawerTest {
    @get:Rule
    val composeRule = createComposeRule()
    private val saved = mutableListOf<Int>()

    private fun show(selected: Int?) {
        composeRule.setContent {
            FintrackTheme(darkTheme = false) {
                DayGridDrawer(
                    spec = DayGridSpec("Tanggal", selected, LocalDate.parse("2026-12-03")),
                    actions = PickerActions(onPick = { saved += it }, onClose = {}),
                )
            }
        }
    }

    @Test
    fun `given a tapped day when Simpan is pressed then that day is saved (DOC-08)`() {
        show(selected = 10)
        composeRule.onNodeWithContentDescription("Tanggal 15").performClick()
        composeRule.onNodeWithText("Setiap tanggal 15 \u00b7 bulan ini Selasa").assertExists()
        assertThat(saved).isEmpty()
        composeRule.onNodeWithText("Simpan").performScrollTo().performClick()
        assertThat(saved).containsExactly(15)
    }

    @Test
    fun `given no selected day when rendered then Simpan is disabled (DOC-08)`() {
        show(selected = null)
        composeRule.onNodeWithText("Simpan").assertIsNotEnabled()
    }

    @Test
    fun `given days after the 28th when rendered then they cannot be picked (DOC-08)`() {
        show(selected = null)
        composeRule.onNodeWithContentDescription("Tanggal 29").assertIsNotEnabled()
    }

    @Test
    fun `given the calendar card when rendered then weekday names and the month title show (DOC-08)`() {
        show(selected = null)
        composeRule.onNodeWithText("Min").assertExists()
        composeRule.onNodeWithText("Desember 2026").assertExists()
    }
}
