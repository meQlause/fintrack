package com.meqlause.fintrack.feature.credit.instalment

internal sealed interface InstalmentDetailUiState {
    data object Loading : InstalmentDetailUiState

    data object Missing : InstalmentDetailUiState

    data object Closed : InstalmentDetailUiState

    data class Success(
        val instalmentRow: InstalmentRow,
        val confirmDelete: Boolean,
    ) : InstalmentDetailUiState
}
