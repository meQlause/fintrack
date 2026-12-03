package com.meqlause.fintrack.feature.investment.detail

import com.meqlause.fintrack.core.domain.investment.InvestmentDetail

internal data class InvestmentDetailUiState(
    val loaded: Boolean = false,
    val detail: InvestmentDetail? = null,
    val valuation: String? = null,
)
