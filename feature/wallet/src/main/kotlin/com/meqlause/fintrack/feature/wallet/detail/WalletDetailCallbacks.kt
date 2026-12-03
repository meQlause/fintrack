package com.meqlause.fintrack.feature.wallet.detail

internal data class WalletDetailCallbacks(
    val onBack: () -> Unit = {},
    val onToggleExpanded: () -> Unit = {},
    val onUse: () -> Unit = {},
    val onTransfer: () -> Unit = {},
)
