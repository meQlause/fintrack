package com.meqlause.fintrack.feature.transaction.shortcut

import com.meqlause.fintrack.core.domain.quickentry.QuickEntryError
import com.meqlause.fintrack.core.model.Category
import com.meqlause.fintrack.core.model.CategoryId
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.QuickEntryId
import com.meqlause.fintrack.core.model.TransactionType
import com.meqlause.fintrack.core.model.WalletId
import com.meqlause.fintrack.feature.transaction.edit.EditCatalog

internal data class ShortcutDraft(
    val name: String = "",
    val type: TransactionType = TransactionType.EXPENSE,
    val rupiahDigits: String = "",
    val categoryId: CategoryId? = null,
    val walletId: WalletId? = null,
    val note: String = "",
) {
    val amount: Money get() = Money(rupiahDigits.toLongOrNull() ?: 0L)
}

internal enum class ShortcutSheet {
    CATEGORY,
    WALLET,
}

internal data class ShortcutFormStatus(
    val editedId: QuickEntryId? = null,
    val openSheet: ShortcutSheet? = null,
    val errors: Set<QuickEntryError> = emptySet(),
    val isSaved: Boolean = false,
)

internal data class ShortcutFormUiState(
    val draft: ShortcutDraft = ShortcutDraft(),
    val catalog: EditCatalog = EditCatalog(),
    val status: ShortcutFormStatus = ShortcutFormStatus(),
) {
    val isEditing: Boolean get() = status.editedId != null
    val openSheet: ShortcutSheet? get() = status.openSheet

    val categoryChoices: List<Category>
        get() = catalog.categoriesOf(draft.type.shortcutKind())

    val canSave: Boolean
        get() =
            draft.name.isNotBlank() && draft.amount.rupiah > 0L && draft.categoryId != null && draft.walletId != null

    fun withStatus(change: ShortcutFormStatus.() -> ShortcutFormStatus): ShortcutFormUiState =
        copy(status = status.change())

    fun withDraft(change: ShortcutDraft.() -> ShortcutDraft): ShortcutFormUiState = copy(draft = draft.change())
}
