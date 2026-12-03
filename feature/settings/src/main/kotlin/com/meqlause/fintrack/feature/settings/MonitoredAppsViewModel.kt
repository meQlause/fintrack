package com.meqlause.fintrack.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meqlause.fintrack.core.domain.detection.DetectionCounters
import com.meqlause.fintrack.core.domain.detection.NotificationAccess
import com.meqlause.fintrack.core.domain.detection.SupportedApps
import com.meqlause.fintrack.core.domain.repository.MonitoredAppRepository
import com.meqlause.fintrack.core.domain.repository.WalletRepository
import com.meqlause.fintrack.core.model.MonitoredApp
import com.meqlause.fintrack.core.model.Wallet
import com.meqlause.fintrack.core.model.WalletId
import com.meqlause.fintrack.core.ui.picker.PickerOption
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val STOP_TIMEOUT_MS = 5_000L

// FR-081, FR-082, FR-090: drives S-13; every change is written through the monitored app repository
@HiltViewModel
internal class MonitoredAppsViewModel
    @Inject
    constructor(
        private val monitoredApps: MonitoredAppRepository,
        private val wallets: WalletRepository,
        private val access: NotificationAccess,
        private val counters: DetectionCounters,
    ) : ViewModel() {
        private val granted = MutableStateFlow(access.isGranted())
        private val picking = MutableStateFlow<String?>(null)

        val state: StateFlow<MonitoredAppsUiState> =
            combine(monitoredApps.observeAll(), wallets.observeAll(), granted, counters.counts, picking) {
                stored,
                walletList,
                isGranted,
                counts,
                open,
                ->
                MonitoredAppsUiState(
                    accessGranted = isGranted,
                    ignoredCount = counts.ignored,
                    unrecognizedCount = counts.unrecognized,
                    apps = rowsFor(stored, walletList),
                    wallets = walletList.filterNot { it.status.isArchived }.map { walletOption(it) },
                    pickingPackage = open,
                )
            }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), MonitoredAppsUiState())

        fun refreshAccess() {
            granted.value = access.isGranted()
        }

        fun setEnabled(
            packageName: String,
            enabled: Boolean,
        ) {
            updateApp(packageName) { it.copy(isEnabled = enabled) }
        }

        fun openPicker(packageName: String) {
            picking.value = packageName
        }

        fun dismissPicker() {
            picking.value = null
        }

        fun pickWallet(option: PickerOption) {
            val packageName = picking.value ?: return
            picking.value = null
            updateApp(packageName) { it.copy(defaultWalletId = WalletId(option.optionKey.toLong())) }
        }

        private fun rowsFor(
            stored: List<MonitoredApp>,
            walletList: List<Wallet>,
        ): List<MonitoredAppRow> {
            val byPackage = stored.associateBy { it.packageName }
            return SupportedApps.displayNames.map { (packageName, name) ->
                val monitored = byPackage[packageName]
                val chosen = walletList.firstOrNull { it.walletId == monitored?.defaultWalletId }
                MonitoredAppRow(
                    packageName = packageName,
                    displayName = name,
                    isEnabled = monitored?.isEnabled == true,
                    defaultWalletId = monitored?.defaultWalletId,
                    defaultWalletName = chosen?.profile?.name,
                    lastNotificationAt = monitored?.lastNotificationAt,
                )
            }
        }

        private fun walletOption(wallet: Wallet): PickerOption =
            PickerOption(optionKey = wallet.walletId.value.toString(), label = wallet.profile.name)

        private fun updateApp(
            packageName: String,
            transform: (MonitoredApp) -> MonitoredApp,
        ) {
            viewModelScope.launch {
                val stored = monitoredApps.find(packageName) ?: newApp(packageName)
                monitoredApps.upsert(transform(stored))
            }
        }

        private fun newApp(packageName: String): MonitoredApp =
            MonitoredApp(
                packageName = packageName,
                displayName = SupportedApps.displayNames.getValue(packageName),
                isEnabled = false,
                defaultWalletId = null,
                lastNotificationAt = null,
            )
    }
