package com.meqlause.fintrack.feature.wallet.component

internal data class WalletRowActions(
    val onOpen: () -> Unit,
    val onEdit: () -> Unit,
)
