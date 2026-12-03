package com.meqlause.fintrack.core.testing.data

import com.meqlause.fintrack.core.model.Audit
import java.time.Instant

private const val SAMPLE_EPOCH_MILLIS: Long = 1_700_000_000_000L

internal fun anInstant(offsetMillis: Long = 0L): Instant = Instant.ofEpochMilli(SAMPLE_EPOCH_MILLIS + offsetMillis)

internal fun anAudit(): Audit = Audit(createdAt = anInstant(), updatedAt = anInstant(OFFSET_UPDATED_MILLIS))

private const val OFFSET_UPDATED_MILLIS: Long = 1_000L
