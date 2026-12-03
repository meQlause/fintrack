package com.meqlause.fintrack.core.data.mapper

import com.meqlause.fintrack.core.database.entity.AppearanceColumns
import com.meqlause.fintrack.core.database.entity.AuditColumns
import com.meqlause.fintrack.core.model.Appearance
import com.meqlause.fintrack.core.model.Audit
import java.time.Instant

internal fun Long.toInstant(): Instant = Instant.ofEpochMilli(this)

internal fun AuditColumns.toAudit(): Audit = Audit(createdAt = createdAt.toInstant(), updatedAt = updatedAt.toInstant())

internal fun Audit.toColumns(): AuditColumns =
    AuditColumns(createdAt = createdAt.toEpochMilli(), updatedAt = updatedAt.toEpochMilli())

internal fun AppearanceColumns.toAppearance(): Appearance = Appearance(iconKey = iconKey, colorKey = colorKey)

internal fun Appearance.toColumns(): AppearanceColumns = AppearanceColumns(iconKey = iconKey, colorKey = colorKey)
