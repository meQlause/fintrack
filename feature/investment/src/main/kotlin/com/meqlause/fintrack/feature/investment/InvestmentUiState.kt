package com.meqlause.fintrack.feature.investment

import com.meqlause.fintrack.core.domain.investment.InvestmentPortfolio

internal data class InvestmentUiState(
    val portfolio: InvestmentPortfolio? = null,
    val draft: InvestmentDraft? = null,
)
