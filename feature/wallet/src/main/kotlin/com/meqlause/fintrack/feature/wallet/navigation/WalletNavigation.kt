package com.meqlause.fintrack.feature.wallet.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.meqlause.fintrack.core.model.WalletId
import com.meqlause.fintrack.core.model.WalletType
import com.meqlause.fintrack.feature.wallet.WalletRoute

public object WalletNavigation {
    public fun register(
        builder: NavGraphBuilder,
        onOpenDetail: (WalletId, WalletType) -> Unit,
        onOpenLoans: () -> Unit,
    ) {
        builder.composable<WalletDestination> {
            WalletRoute(onOpenDetail = onOpenDetail, onOpenLoans = onOpenLoans)
        }
    }
}
