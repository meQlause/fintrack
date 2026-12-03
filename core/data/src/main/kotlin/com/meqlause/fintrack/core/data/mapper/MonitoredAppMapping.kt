package com.meqlause.fintrack.core.data.mapper

import com.meqlause.fintrack.core.database.entity.MonitoredAppEntity
import com.meqlause.fintrack.core.model.MonitoredApp
import com.meqlause.fintrack.core.model.WalletId

internal fun MonitoredAppEntity.toMonitoredApp(): MonitoredApp =
    MonitoredApp(
        packageName = packageName,
        displayName = displayName,
        isEnabled = isEnabled,
        defaultWalletId = defaultWalletId?.let(::WalletId),
        lastNotificationAt = lastNotificationAt?.toInstant(),
    )

internal fun MonitoredApp.toEntity(): MonitoredAppEntity =
    MonitoredAppEntity(
        packageName = packageName,
        displayName = displayName,
        isEnabled = isEnabled,
        defaultWalletId = defaultWalletId?.value,
        lastNotificationAt = lastNotificationAt?.toEpochMilli(),
    )
