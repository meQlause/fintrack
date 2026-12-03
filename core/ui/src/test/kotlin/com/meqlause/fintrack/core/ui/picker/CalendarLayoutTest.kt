package com.meqlause.fintrack.core.ui.picker

import assertk.assertThat
import assertk.assertions.containsExactly
import assertk.assertions.isEqualTo
import assertk.assertions.isNull
import org.junit.Test
import java.time.LocalDate
import java.time.YearMonth

class CalendarLayoutTest {
    private val december = YearMonth.of(2026, 12)

    @Test
    fun `given December 2026 when laid out then one blank leads and 31 days follow (DOC-08)`() {
        val slots = monthSlots(december)
        assertThat(slots.size).isEqualTo(32)
        assertThat(slots.first()).isNull()
        assertThat(slots[1]).isEqualTo(LocalDate.parse("2026-12-01"))
    }

    @Test
    fun `given a month starting on Monday when laid out then no blank leads (DOC-08)`() {
        assertThat(monthSlots(YearMonth.of(2026, 6)).first()).isEqualTo(LocalDate.parse("2026-06-01"))
    }

    @Test
    fun `given a day when named then the Indonesian weekday of that day in the month shows (DOC-08)`() {
        assertThat(listOf(weekdayName(december, 10), weekdayName(december, 13)))
            .containsExactly("Kamis", "Minggu")
    }

    @Test
    fun `given a month when titled then it reads in Indonesian with a capital (DOC-08)`() {
        assertThat(monthTitle(december)).isEqualTo("Desember 2026")
    }
}
