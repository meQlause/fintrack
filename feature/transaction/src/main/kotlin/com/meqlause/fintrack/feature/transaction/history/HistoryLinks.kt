package com.meqlause.fintrack.feature.transaction.history

internal data class HistoryLinks(
    val onOpenTransaction: (Long) -> Unit,
    val onAdd: () -> Unit,
)
