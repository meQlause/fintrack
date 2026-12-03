package com.meqlause.fintrack.feature.transaction.detail

internal data class TransactionDetailUiState(
    val isLoaded: Boolean = false,
    val detail: TransactionDetail? = null,
    val isDeletePending: Boolean = false,
    val isClosed: Boolean = false,
)
