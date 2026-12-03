package com.meqlause.fintrack.feature.inbox

import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.TransactionType
import com.meqlause.fintrack.core.ui.picker.PickerOption

internal data class InboxUiState(
    val isLoaded: Boolean = false,
    val hasAccess: Boolean = true,
    val pending: InboxPending = InboxPending(),
    val resolved: List<InboxResolvedUi> = emptyList(),
    val options: InboxOptions = InboxOptions(),
    val undoItemId: Long? = null,
) {
    val canDismissAll: Boolean get() = hasAccess && !pending.isEmpty
}

internal data class InboxPending(
    val cards: List<InboxCardUi> = emptyList(),
    val pairs: List<InboxPairUi> = emptyList(),
) {
    val isEmpty: Boolean get() = cards.isEmpty() && pairs.isEmpty()
}

internal data class InboxOptions(
    val wallets: List<PickerOption> = emptyList(),
    val expenses: List<PickerOption> = emptyList(),
    val incomes: List<PickerOption> = emptyList(),
)

internal data class InboxCardUi(
    val itemId: Long,
    val text: InboxCardText,
    val amount: Money,
    val type: TransactionType,
    val wallet: InboxSlot,
    val category: InboxSlot,
)

internal data class InboxCardText(
    val sourceLabel: String,
    val timeLabel: String,
    val merchant: String,
)

internal data class InboxSlot(
    val slotId: Long?,
    val name: String?,
)

internal data class InboxPairUi(
    val fromItemId: Long,
    val toItemId: Long,
    val from: InboxSlot,
    val target: InboxSlot,
    val amount: Money,
)

internal data class InboxResolvedUi(
    val itemId: Long,
    val label: String,
    val amount: Money,
    val type: TransactionType,
    val isConfirmed: Boolean,
)

internal data class InboxEdit(
    val walletId: Long? = null,
    val categoryId: Long? = null,
)

internal data class InboxLocal(
    val edits: Map<Long, InboxEdit> = emptyMap(),
    val separated: Set<Long> = emptySet(),
    val undoItemId: Long? = null,
)
