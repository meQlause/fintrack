package com.meqlause.fintrack.core.ui.picker

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isNull
import org.junit.Test
import java.time.LocalDate

class DateRangePickTest {
    private val start = LocalDate.parse("2026-11-10")

    // FR-113: the second tap on or after the start closes the range
    @Test
    fun `given an open start when a later day is tapped then the range closes (FR-113)`() {
        val closed = DateRangePick(start).tapped(LocalDate.parse("2026-11-20"))
        assertThat(closed.toRange()).isEqualTo(start..LocalDate.parse("2026-11-20"))
    }

    // FR-113: an end before the start restarts the range from the tapped day
    @Test
    fun `given an open start when an earlier day is tapped then it becomes the new start (FR-113)`() {
        val restarted = DateRangePick(start).tapped(LocalDate.parse("2026-11-02"))
        assertThat(restarted.start).isEqualTo(LocalDate.parse("2026-11-02"))
        assertThat(restarted.toRange()).isNull()
    }

    // FR-113: tapping again on a finished range begins a new one
    @Test
    fun `given a finished range when a day is tapped then a new open range starts (FR-113)`() {
        val fresh = DateRangePick.from(start..LocalDate.parse("2026-11-20")).tapped(LocalDate.parse("2026-11-25"))
        assertThat(fresh).isEqualTo(DateRangePick(LocalDate.parse("2026-11-25")))
    }
}
