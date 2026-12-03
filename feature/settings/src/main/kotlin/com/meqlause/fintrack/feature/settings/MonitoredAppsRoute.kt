package com.meqlause.fintrack.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.meqlause.fintrack.core.ui.notification.NotificationAccessGate

@Composable
internal fun MonitoredAppsRoute(onBack: () -> Unit) {
    val viewModel: MonitoredAppsViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    LifecycleResumeEffect(Unit) {
        viewModel.refreshAccess()
        onPauseOrDispose {}
    }
    NotificationAccessGate { requestAccess ->
        MonitoredAppsScreen(
            state = state,
            callbacks =
                MonitoredAppsCallbacks(
                    onBack = onBack,
                    onOpenAccessSettings = requestAccess,
                    onToggle = viewModel::setEnabled,
                    onOpenPicker = viewModel::openPicker,
                    onPickWallet = viewModel::pickWallet,
                    onDismissPicker = viewModel::dismissPicker,
                ),
        )
    }
}
