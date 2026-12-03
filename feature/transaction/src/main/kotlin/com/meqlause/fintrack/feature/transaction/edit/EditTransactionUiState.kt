package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.domain.quickentry.QuickEntryError
import com.meqlause.fintrack.core.domain.transaction.TransactionError
import com.meqlause.fintrack.core.model.Category
import com.meqlause.fintrack.core.model.QuickEntry
import com.meqlause.fintrack.core.model.TransactionType
import java.time.Instant

internal data class EditTransactionUiState(
    val form: TransactionForm = TransactionForm(),
    val catalog: EditCatalog = EditCatalog(),
    val record: EditRecord = EditRecord(existing = null, occurredAt = Instant.EPOCH, dateLabel = ""),
    val status: SheetStatus = SheetStatus(),
    val shortcutState: ShortcutState = ShortcutState(),
    val extras: ExtraForms = ExtraForms(),
) {
    val keypadField: KeypadField get() = status.keypadField
    val openSheet: EditSheet? get() = status.openSheet
    val errors: Set<TransactionError> get() = status.errors
    val isSaved: Boolean get() = status.isSaved
    val shortcuts: List<QuickEntry> get() = shortcutState.shortcuts
    val removedShortcut: QuickEntry? get() = shortcutState.removedShortcut
    val keepAsShortcut: Boolean get() = shortcutState.keepAsShortcut
    val shortcutName: String get() = shortcutState.shortcutName
    val appliedShortcut: Boolean get() = shortcutState.appliedShortcut
    val shortcutErrors: Set<QuickEntryError> get() = shortcutState.shortcutErrors
    val instalment: InstalmentForm get() = extras.instalment
    val loan: LoanForm? get() = extras.loan
    val newCategory: CategoryForm? get() = extras.newCategory

    fun withStatus(change: SheetStatus.() -> SheetStatus): EditTransactionUiState = copy(status = status.change())

    fun withShortcuts(change: ShortcutState.() -> ShortcutState): EditTransactionUiState =
        copy(shortcutState = shortcutState.change())

    fun withExtras(change: ExtraForms.() -> ExtraForms): EditTransactionUiState = copy(extras = extras.change())

    val isEditing: Boolean
        get() = record.existing != null

    val offersInstalment: Boolean
        get() = !isEditing && form.type == TransactionType.EXPENSE && catalog.isCreditWallet(form.walletId)

    val instalmentActive: Boolean
        get() = offersInstalment && instalment.enabled

    val canKeepShortcut: Boolean
        get() = !isEditing && !appliedShortcut && !form.isTransfer && loan == null

    val offersShortcutChip: Boolean
        get() = !isEditing && isPlainDraft

    private val isPlainDraft: Boolean
        get() = loan == null && !form.isTransfer

    val canSave: Boolean
        get() = form.amount.rupiah > 0L && form.walletId != null && isReadyToSave()

    val categoryChoices: List<Category>
        get() = form.type.categoryKind()?.let(catalog::categoriesOf) ?: emptyList()

    private fun isReadyToSave(): Boolean =
        when (val pinjaman = loan) {
            null -> isRouteChosen() && (!instalmentActive || instalment.tenor != null)
            else -> pinjaman.personName.isNotBlank()
        }

    private fun isRouteChosen(): Boolean = if (form.isTransfer) form.targetWalletId != null else form.categoryId != null
}

internal data class SheetStatus(
    val keypadField: KeypadField = KeypadField.AMOUNT,
    val openSheet: EditSheet? = null,
    val errors: Set<TransactionError> = emptySet(),
    val isSaved: Boolean = false,
)

internal data class ShortcutState(
    val shortcuts: List<QuickEntry> = emptyList(),
    val removedShortcut: QuickEntry? = null,
    val keepAsShortcut: Boolean = false,
    val shortcutName: String = "",
    val appliedShortcut: Boolean = false,
    val shortcutErrors: Set<QuickEntryError> = emptySet(),
)

internal data class ExtraForms(
    val instalment: InstalmentForm = InstalmentForm(),
    val loan: LoanForm? = null,
    val newCategory: CategoryForm? = null,
)
