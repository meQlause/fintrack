package com.meqlause.fintrack.feature.transaction.history

import com.meqlause.fintrack.core.domain.period.Period
import com.meqlause.fintrack.core.model.Transaction
import java.time.LocalDate
import java.time.ZoneId

internal fun Transaction.matches(
    filter: HistoryFilter,
    date: LocalDate,
): Boolean =
    filter.type.accepts(movement.type) &&
        (filter.dayOfMonth == null || date.dayOfMonth == filter.dayOfMonth) &&
        (filter.walletId == null || filter.walletId in listOfNotNull(routing.walletId, routing.targetWalletId)) &&
        (filter.categoryId == null || routing.categoryId == filter.categoryId) &&
        matchesQuery(filter.query)

private fun Transaction.matchesQuery(query: String): Boolean =
    query.isBlank() ||
        memo.note.contains(query, ignoreCase = true) ||
        memo.merchant.contains(query, ignoreCase = true)

internal fun Transaction.dateIn(zone: ZoneId): LocalDate = timing.occurredAt.atZone(zone).toLocalDate()

internal fun isInPeriod(
    date: LocalDate,
    period: Period,
): Boolean = date in period.startDate..period.endDate
