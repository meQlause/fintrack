package com.meqlause.fintrack.feature.inbox

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.meqlause.fintrack.core.ui.notification.NotificationAccessGate

@Composable
internal fun InboxRoute(onBack: () -> Unit) {
    val viewModel: InboxViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    NotificationAccessGate { requestAccess ->
        val actions =
            InboxActions(
                onBack = onBack,
                onDismissAll = viewModel::dismissEverything,
                onUndo = viewModel::undoDismiss,
                onUndoShown = viewModel::clearUndo,
                onEnableAccess = requestAccess,
                items =
                    InboxItemActions(
                        onConfirm = viewModel::confirmCard,
                        onDismiss = viewModel::dismissCard,
                        onConfirmPair = viewModel::confirmPair,
                        onSplitPair = viewModel::splitPair,
                        onChooseWallet = viewModel::chooseWallet,
                        onChooseCategory = viewModel::chooseCategory,
                    ),
            )
        InboxScreen(state = state, actions = actions)
    }
}
