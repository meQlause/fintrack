package com.meqlause.fintrack.feature.investment

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isTrue
import com.meqlause.fintrack.core.domain.investment.InvestmentValuation
import com.meqlause.fintrack.core.model.InvestKind
import com.meqlause.fintrack.core.model.Money
import org.junit.Test

class InvestmentLogicTest {
    @Test
    fun `given every kind when labelled then each has its own string (ADR-017)`() {
        val labels = InvestKind.entries.map { InvestmentLabels.kindRes(it) }
        assertThat(labels.toSet().size).isEqualTo(InvestKind.entries.size)
    }

    @Test
    fun `given tenths of a percent when formatted then they read with a decimal comma (FR-173)`() {
        assertThat(InvestmentLabels.percentText(40L)).isEqualTo("4,0")
        assertThat(InvestmentLabels.percentText(-25L)).isEqualTo("-2,5")
    }

    @Test
    fun `given a gain and a loss when the gain line is built then the signs follow (FR-173)`() {
        val gain = InvestmentValuation(Money(2_000_000L), Money(2_080_000L), null)
        val loss = InvestmentValuation(Money(2_000_000L), Money(1_900_000L), null)
        assertThat(InvestmentLabels.gainLine(gain).endsWith("(+4,0%)")).isTrue()
        assertThat(InvestmentLabels.gainLine(loss).endsWith("(-5,0%)")).isTrue()
    }

    @Test
    fun `given a draft when name or kind is missing then it cannot be saved (FR-170)`() {
        assertThat(InvestmentDraft().canSave).isFalse()
        assertThat(InvestmentDraft(name = "Emas").canSave).isFalse()
        assertThat(InvestmentDraft(kind = InvestKind.GOLD).canSave).isFalse()
        assertThat(InvestmentDraft(name = "Emas", kind = InvestKind.GOLD).canSave).isTrue()
        assertThat(InvestmentDraft(name = "Emas") == InvestmentDraft(name = "Emas")).isTrue()
    }

    @Test
    fun `given the keypad when digits are typed then zero is replaced and length is capped (FR-172)`() {
        assertThat(KeypadDigits.append("0", "7")).isEqualTo("7")
        assertThat(KeypadDigits.append("123456789012", "3")).isEqualTo("123456789012")
        assertThat(KeypadDigits.backspace("")).isEqualTo("")
        assertThat(KeypadDigits.toMoney("")).isEqualTo(Money(0L))
    }
}
