package com.meqlause.fintrack.core.data.mapper

import com.meqlause.fintrack.core.database.entity.BudgetAlertLogEntity
import com.meqlause.fintrack.core.model.BudgetAlertLog
import com.meqlause.fintrack.core.model.BudgetId
import java.time.Instant

internal fun BudgetAlertLogEntity.toLog(): BudgetAlertLog =
    BudgetAlertLog(
        budgetId = BudgetId(budgetId),
        periodStart = Instant.ofEpochMilli(periodStart),
        threshold = threshold,
        notifiedAt = Instant.ofEpochMilli(notifiedAt),
    )

internal fun BudgetAlertLog.toEntity(): BudgetAlertLogEntity =
    BudgetAlertLogEntity(
        budgetId = budgetId.value,
        periodStart = periodStart.toEpochMilli(),
        threshold = threshold,
        notifiedAt = notifiedAt.toEpochMilli(),
    )
