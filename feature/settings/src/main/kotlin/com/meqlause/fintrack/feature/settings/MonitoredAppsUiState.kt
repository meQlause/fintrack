package com.meqlause.fintrack.feature.settings

import com.meqlause.fintrack.core.model.WalletId
import com.meqlause.fintrack.core.ui.picker.PickerOption
import java.time.Instant

internal data class MonitoredAppRow(
    val packageName: String,
    val displayName: String,
    val isEnabled: Boolean,
    val defaultWalletId: WalletId?,
    val defaultWalletName: String?,
    val lastNotificationAt: Instant?,
)

internal data class MonitoredAppsUiState(
    val accessGranted: Boolean = false,
    val ignoredCount: Int = 0,
    val unrecognizedCount: Int = 0,
    val apps: List<MonitoredAppRow> = emptyList(),
    val wallets: List<PickerOption> = emptyList(),
    val pickingPackage: String? = null,
)
