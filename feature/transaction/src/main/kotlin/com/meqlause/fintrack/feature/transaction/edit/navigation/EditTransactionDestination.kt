package com.meqlause.fintrack.feature.transaction.edit.navigation

import kotlinx.serialization.Serializable

@Serializable
public data class EditTransactionDestination(
    public val transactionId: Long? = null,
    public val quickEntryId: Long? = null,
)
