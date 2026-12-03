package com.meqlause.fintrack.core.domain.budget

import com.meqlause.fintrack.core.domain.port.BudgetAlertNotifier

internal class RecordingBudgetAlertNotifier : BudgetAlertNotifier {
    val alerts = mutableListOf<BudgetAlert>()

    override fun show(alert: BudgetAlert) {
        alerts += alert
    }
}
