package com.meqlause.fintrack.feature.wallet

import com.meqlause.fintrack.core.domain.networth.NetWorth
import java.time.LocalDate

internal sealed interface WalletUiState {
    data object Loading : WalletUiState

    data class Empty(
        val sheet: WalletSheet,
    ) : WalletUiState {
        val editor: WalletEditor? get() = sheet.editor
        val picker: WalletPicker? get() = sheet.picker
    }

    data class Success(
        val netWorth: NetWorth,
        val sections: List<WalletSection>,
        val archived: List<WalletItem>,
        val archivedExpanded: Boolean,
        val sheet: WalletSheet,
    ) : WalletUiState {
        val editor: WalletEditor? get() = sheet.editor
        val picker: WalletPicker? get() = sheet.picker
    }
}

internal data class WalletSheet(
    val editor: WalletEditor?,
    val picker: WalletPicker?,
    val today: LocalDate,
)
