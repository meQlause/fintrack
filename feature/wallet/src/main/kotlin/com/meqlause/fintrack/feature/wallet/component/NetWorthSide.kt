package com.meqlause.fintrack.feature.wallet.component

internal data class NetWorthSide(
    val title: String,
    val total: String,
    val rows: List<NetWorthPart>,
    val isDebt: Boolean,
)
