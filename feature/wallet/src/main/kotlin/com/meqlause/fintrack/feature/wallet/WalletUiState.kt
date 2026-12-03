package com.meqlause.fintrack.feature.wallet

import com.meqlause.fintrack.core.domain.networth.NetWorth

internal sealed interface WalletUiState {
    data object Loading : WalletUiState

    data class Empty(
        val editor: WalletEditor?,
        val picker: WalletPicker?,
    ) : WalletUiState

    data class Success(
        val netWorth: NetWorth,
        val sections: List<WalletSection>,
        val archived: List<WalletItem>,
        val archivedExpanded: Boolean,
        val editor: WalletEditor?,
        val picker: WalletPicker?,
    ) : WalletUiState
}
