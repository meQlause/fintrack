package com.meqlause.fintrack.feature.investment

import com.meqlause.fintrack.core.domain.investment.InvestmentValuation
import com.meqlause.fintrack.core.model.InvestKind
import com.meqlause.fintrack.core.ui.format.AmountSign
import com.meqlause.fintrack.core.ui.format.MoneyFormatter
import kotlin.math.abs

internal object InvestmentLabels {
    fun kindRes(kind: InvestKind): Int =
        when (kind) {
            InvestKind.MUTUAL_FUND -> R.string.investment_kind_mutual_fund
            InvestKind.STOCK -> R.string.investment_kind_stock
            InvestKind.GOLD -> R.string.investment_kind_gold
            InvestKind.DEPOSIT -> R.string.investment_kind_deposit
            InvestKind.CRYPTO -> R.string.investment_kind_crypto
            InvestKind.OTHER -> R.string.investment_kind_other
        }

    fun gainLine(valuation: InvestmentValuation): String {
        val sign = if (valuation.gainTenthPercent < 0L) "" else "+"
        val money = MoneyFormatter.formatSigned(valuation.gain, AmountSign.PLUS)
        return "$money ($sign${percentText(valuation.gainTenthPercent)}%)"
    }

    fun percentText(tenths: Long): String {
        val magnitude = abs(tenths)
        val sign = if (tenths < 0L) "-" else ""
        return "$sign${magnitude / TENTHS},${magnitude % TENTHS}"
    }

    private const val TENTHS = 10L
}
