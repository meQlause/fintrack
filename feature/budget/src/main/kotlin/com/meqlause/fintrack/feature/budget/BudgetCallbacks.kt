package com.meqlause.fintrack.feature.budget

internal data class BudgetCallbacks(
    val onBack: () -> Unit = {},
    val onAdd: () -> Unit = {},
    val onEdit: (BudgetRow) -> Unit = {},
    val onPick: (BudgetTarget) -> Unit = {},
    val editor: BudgetEditorCallbacks = BudgetEditorCallbacks(),
)
