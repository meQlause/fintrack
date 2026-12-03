package com.meqlause.fintrack.feature.wallet.detail

import com.meqlause.fintrack.feature.wallet.WalletItem

internal sealed interface WalletDetailUiState {
    data object Loading : WalletDetailUiState

    data object Missing : WalletDetailUiState

    data class Success(
        val item: WalletItem,
        val rows: List<WalletDetailRow>,
        val expanded: Boolean,
        val stats: WalletDetailStats = WalletDetailStats.EMPTY,
    ) : WalletDetailUiState
}
