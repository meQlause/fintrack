package com.meqlause.fintrack.feature.loan.list

import com.meqlause.fintrack.core.model.LoanDirection

internal data class LoanListUiState(
    val direction: LoanDirection = LoanDirection.LENT,
    val groups: List<LoanPersonGroup> = emptyList(),
    val settled: List<LoanListRow> = emptyList(),
)
