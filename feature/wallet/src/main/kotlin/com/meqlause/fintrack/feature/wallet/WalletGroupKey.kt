package com.meqlause.fintrack.feature.wallet

import com.meqlause.fintrack.core.model.WalletType

internal enum class WalletGroupKey {
    CASH,
    BANK,
    EWALLET,
    CREDIT,
    INVESTMENT,
    OTHER,
    ;

    companion object {
        fun forType(type: WalletType): WalletGroupKey =
            when (type) {
                WalletType.CASH -> CASH
                WalletType.BANK -> BANK
                WalletType.EWALLET -> EWALLET
                WalletType.CREDIT_CARD, WalletType.PAYLATER -> CREDIT
                WalletType.INVESTMENT -> INVESTMENT
                WalletType.OTHER -> OTHER
            }
    }
}
