package com.meqlause.fintrack.feature.wallet

import com.meqlause.fintrack.core.model.InvestKind
import com.meqlause.fintrack.core.model.WalletType

internal object WalletLabels {
    fun type(type: WalletType): Int =
        when (type) {
            WalletType.CASH -> R.string.wallet_type_cash
            WalletType.BANK -> R.string.wallet_type_bank
            WalletType.EWALLET -> R.string.wallet_type_ewallet
            WalletType.CREDIT_CARD -> R.string.wallet_type_credit_card
            WalletType.PAYLATER -> R.string.wallet_type_paylater
            WalletType.INVESTMENT -> R.string.wallet_type_investment
            WalletType.OTHER -> R.string.wallet_type_other
        }

    fun group(group: WalletGroupKey): Int =
        when (group) {
            WalletGroupKey.CASH -> R.string.wallet_group_cash
            WalletGroupKey.BANK -> R.string.wallet_group_bank
            WalletGroupKey.EWALLET -> R.string.wallet_group_ewallet
            WalletGroupKey.CREDIT -> R.string.wallet_group_credit
            WalletGroupKey.INVESTMENT -> R.string.wallet_group_investment
            WalletGroupKey.OTHER -> R.string.wallet_group_other
        }

    fun typeHint(type: WalletType): Int? =
        when (type) {
            WalletType.CASH -> R.string.wallet_type_hint_cash
            WalletType.BANK -> R.string.wallet_type_hint_bank
            WalletType.EWALLET -> R.string.wallet_type_hint_ewallet
            WalletType.CREDIT_CARD -> R.string.wallet_type_hint_credit_card
            WalletType.PAYLATER -> R.string.wallet_type_hint_paylater
            WalletType.INVESTMENT -> R.string.wallet_type_hint_investment
            WalletType.OTHER -> null
        }

    fun investKind(kind: InvestKind): Int =
        when (kind) {
            InvestKind.MUTUAL_FUND -> R.string.wallet_kind_mutual_fund
            InvestKind.STOCK -> R.string.wallet_kind_stock
            InvestKind.GOLD -> R.string.wallet_kind_gold
            InvestKind.DEPOSIT -> R.string.wallet_kind_deposit
            InvestKind.CRYPTO -> R.string.wallet_kind_crypto
            InvestKind.OTHER -> R.string.wallet_kind_other
        }
}
