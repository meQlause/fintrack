package com.meqlause.fintrack.feature.category

internal data class ArchiveOfferCallbacks(
    val onConfirm: () -> Unit = {},
    val onDismiss: () -> Unit = {},
)
