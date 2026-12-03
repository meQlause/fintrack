package com.meqlause.fintrack.feature.dashboard

import com.meqlause.fintrack.core.model.Appearance
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.TransactionId
import com.meqlause.fintrack.core.model.TransactionType

internal data class HomeRecent(
    val transactionId: TransactionId,
    val title: String?,
    val amount: Money,
    val type: TransactionType,
    val stamp: Stamp,
    val style: Style = Style(),
) {
    data class Stamp(
        val walletName: String,
        val whenLabel: String,
    )

    data class Style(
        val appearance: Appearance = Appearance("other", "gray"),
        val auto: Boolean = false,
    )
}
