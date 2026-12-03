package com.meqlause.fintrack.feature.transaction.detail

internal data class TransactionDetailCallbacks(
    val onBack: () -> Unit,
    val onShortcuts: () -> Unit,
    val onEdit: () -> Unit,
    val onDuplicate: () -> Unit,
    val onDelete: () -> Unit,
    val onUndo: () -> Unit,
)
