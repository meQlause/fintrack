package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.model.Transaction
import com.meqlause.fintrack.core.ui.format.DateFormatter
import java.time.Clock
import java.time.Instant
import java.time.LocalDate

internal data class EditRecord(
    val existing: Transaction?,
    val occurredAt: Instant,
    val dateLabel: String,
    val today: LocalDate = LocalDate.ofEpochDay(0L),
)

internal fun recordFor(
    existing: Transaction?,
    clock: Clock,
): EditRecord {
    val instant = existing?.timing?.occurredAt ?: Instant.now(clock)
    val zoned = instant.atZone(clock.zone)
    val label = "${DateFormatter.dayLabel(zoned.toLocalDate(), clock)}, ${DateFormatter.timeLabel(zoned.toLocalTime())}"
    return EditRecord(existing = existing, occurredAt = instant, dateLabel = label, today = LocalDate.now(clock))
}
