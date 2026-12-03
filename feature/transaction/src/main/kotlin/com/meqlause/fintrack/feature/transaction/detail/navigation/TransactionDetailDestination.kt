package com.meqlause.fintrack.feature.transaction.detail.navigation

import kotlinx.serialization.Serializable

@Serializable
public data class TransactionDetailDestination(
    public val transactionId: Long,
)
