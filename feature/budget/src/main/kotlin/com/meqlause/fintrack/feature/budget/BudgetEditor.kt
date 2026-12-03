package com.meqlause.fintrack.feature.budget

internal sealed interface BudgetEditor {
    data object Pick : BudgetEditor

    data class Amount(
        val target: BudgetTarget,
        val digits: String,
    ) : BudgetEditor
}
