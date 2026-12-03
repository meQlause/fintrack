package com.meqlause.fintrack.feature.investment.detail

import com.meqlause.fintrack.feature.investment.AmountSheetCallbacks

internal data class InvestmentDetailCallbacks(
    val onBack: () -> Unit,
    val onOpenValuation: () -> Unit,
    val onTransfer: () -> Unit,
    val valuation: AmountSheetCallbacks,
)
