package com.meqlause.fintrack.feature.wallet.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.core.model.WalletId
import com.meqlause.fintrack.feature.wallet.detail.WalletDetailRoute

public object WalletDetailNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onBack: () -> Unit,
        onUse: (WalletId) -> Unit,
        onTransfer: (WalletId) -> Unit,
    ) {
        builder.composable<WalletDetailDestination> {
            WalletDetailRoute(onBack = onBack, onUse = onUse, onTransfer = onTransfer)
        }
    }
}
