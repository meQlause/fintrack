package com.meqlause.fintrack.feature.wallet

internal data class WalletSection(
    val group: WalletGroupKey,
    val items: List<WalletItem>,
) {
    companion object {
        fun group(active: List<WalletItem>): List<WalletSection> =
            WalletGroupKey.entries.mapNotNull { key ->
                val items = active.filter { WalletGroupKey.forType(it.wallet.kind.type) == key }
                items.takeIf { it.isNotEmpty() }?.let { WalletSection(group = key, items = it) }
            }
    }
}
