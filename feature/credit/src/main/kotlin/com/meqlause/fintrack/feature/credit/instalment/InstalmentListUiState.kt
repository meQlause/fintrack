package com.meqlause.fintrack.feature.credit.instalment

internal sealed interface InstalmentListUiState {
    data object Loading : InstalmentListUiState

    data class Success(
        val rows: List<InstalmentRow>,
        val filter: InstalmentFilter,
    ) : InstalmentListUiState
}
