package com.meqlause.fintrack.feature.credit.detail

import com.meqlause.fintrack.core.model.WalletId

internal data class CreditDetailCallbacks(
    val onBack: () -> Unit = {},
    val bill: Bill = Bill(),
    val entry: Entry = Entry(),
    val days: Days = Days(),
    val plans: Plans = Plans(),
) {
    val onOpenPay: () -> Unit get() = bill.onOpenPay
    val onDismissPay: () -> Unit get() = bill.onDismissPay
    val onPay: () -> Unit get() = bill.onPay
    val onAmountChange: (String) -> Unit get() = entry.onAmountChange
    val onPickSource: (WalletId) -> Unit get() = entry.onPickSource
    val onFillRemaining: () -> Unit get() = entry.onFillRemaining
    val onClearEntry: () -> Unit get() = entry.onClearEntry
    val onOpenPicker: (CreditDay) -> Unit get() = days.onOpenPicker
    val onDismissPicker: () -> Unit get() = days.onDismissPicker
    val onPickDay: (Int) -> Unit get() = days.onPickDay
    val onOpenInstalment: (Long) -> Unit get() = plans.onOpenInstalment
    val onOpenInstalments: () -> Unit get() = plans.onOpenInstalments

    internal data class Bill(
        val onOpenPay: () -> Unit = {},
        val onDismissPay: () -> Unit = {},
        val onPay: () -> Unit = {},
    )

    internal data class Entry(
        val onAmountChange: (String) -> Unit = {},
        val onPickSource: (WalletId) -> Unit = {},
        val onFillRemaining: () -> Unit = {},
        val onClearEntry: () -> Unit = {},
    )

    internal data class Days(
        val onOpenPicker: (CreditDay) -> Unit = {},
        val onDismissPicker: () -> Unit = {},
        val onPickDay: (Int) -> Unit = {},
    )

    internal data class Plans(
        val onOpenInstalment: (Long) -> Unit = {},
        val onOpenInstalments: () -> Unit = {},
    )
}
