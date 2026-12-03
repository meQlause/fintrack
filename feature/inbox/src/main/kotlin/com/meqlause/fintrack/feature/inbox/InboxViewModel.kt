package com.meqlause.fintrack.feature.inbox

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meqlause.fintrack.core.domain.detection.NotificationAccess
import com.meqlause.fintrack.core.domain.inbox.InboxChoice
import com.meqlause.fintrack.core.domain.repository.CategoryRepository
import com.meqlause.fintrack.core.domain.repository.InboxRepository
import com.meqlause.fintrack.core.domain.repository.WalletRepository
import com.meqlause.fintrack.core.model.CategoryId
import com.meqlause.fintrack.core.model.InboxItemId
import com.meqlause.fintrack.core.model.WalletId
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Clock
import javax.inject.Inject

private const val STOP_TIMEOUT_MILLIS = 5_000L

// FR-084 … FR-091, S-07: drives Kotak Masuk; every confirm or dismiss goes through a use case
@HiltViewModel
internal class InboxViewModel
    @Inject
    constructor(
        private val inbox: InboxRepository,
        private val wallets: WalletRepository,
        private val categories: CategoryRepository,
        private val access: NotificationAccess,
        private val commands: InboxCommands,
        private val clock: Clock,
    ) : ViewModel() {
        private val local = MutableStateFlow(InboxLocal())

        val state: StateFlow<InboxUiState> =
            combine(
                inbox.observeAll(),
                wallets.observeAll(),
                categories.observeAll(),
                local,
            ) { items, walletList, cats, edits ->
                val snapshot = InboxSnapshot(items, walletList, cats, hasAccess = access.isGranted())
                buildInboxState(snapshot = snapshot, local = edits, clock = clock)
            }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), InboxUiState())

        fun confirmCard(itemId: Long) {
            val card =
                state.value.pending.cards
                    .firstOrNull { it.itemId == itemId } ?: return
            val walletId = card.wallet.slotId?.let(::WalletId)
            val categoryId = card.category.slotId?.let(::CategoryId)
            viewModelScope.launch { commands.confirm(InboxChoice(InboxItemId(itemId), walletId, categoryId)) }
        }

        fun confirmPair(fromItemId: Long) {
            val pair =
                state.value.pending.pairs
                    .firstOrNull { it.fromItemId == fromItemId } ?: return
            val choice =
                InboxChoice(
                    itemId = InboxItemId(pair.fromItemId),
                    walletId = pair.from.slotId?.let(::WalletId),
                    categoryId = null,
                    targetWalletId = pair.target.slotId?.let(::WalletId),
                    asTransfer = true,
                )
            viewModelScope.launch { commands.confirm(choice) }
        }

        fun splitPair(fromItemId: Long) {
            val pair =
                state.value.pending.pairs
                    .firstOrNull { it.fromItemId == fromItemId } ?: return
            local.value = local.value.copy(separated = local.value.separated + pair.fromItemId + pair.toItemId)
        }

        fun dismissCard(itemId: Long) {
            local.value = local.value.copy(undoItemId = itemId)
            viewModelScope.launch { commands.dismiss(InboxItemId(itemId)) }
        }

        fun undoDismiss() {
            val itemId = local.value.undoItemId ?: return
            local.value = local.value.copy(undoItemId = null)
            viewModelScope.launch { commands.restore(InboxItemId(itemId)) }
        }

        fun clearUndo() {
            local.value = local.value.copy(undoItemId = null)
        }

        fun dismissEverything() {
            viewModelScope.launch { commands.dismissAll() }
        }

        fun chooseCategory(
            itemId: Long,
            categoryId: Long,
        ) = editCard(itemId) { copy(categoryId = categoryId) }

        fun chooseWallet(
            itemId: Long,
            walletId: Long,
        ) = editCard(itemId) { copy(walletId = walletId) }

        private fun editCard(
            itemId: Long,
            change: InboxEdit.() -> InboxEdit,
        ) {
            val current = local.value
            val edit = (current.edits[itemId] ?: InboxEdit()).change()
            local.value = current.copy(edits = current.edits + (itemId to edit))
        }
    }
