package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.domain.transaction.DraftRouting
import com.meqlause.fintrack.core.domain.transaction.TransactionDraft
import com.meqlause.fintrack.core.model.CategoryKind
import com.meqlause.fintrack.core.model.Memo
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.Movement
import com.meqlause.fintrack.core.model.Transaction
import com.meqlause.fintrack.core.model.TransactionType
import com.meqlause.fintrack.feature.transaction.TransactionSources

internal fun EditTransactionUiState.toDraft(): TransactionDraft {
    val form = this.form
    return TransactionDraft(
        existing = record.existing,
        movement =
            Movement(
                type = form.type,
                amount = form.amount,
                feeAmount = if (form.isTransfer) form.feeAmount else Money(0L),
            ),
        routing =
            DraftRouting(
                walletId = form.walletId,
                targetWalletId = form.targetWalletId.takeIf { form.isTransfer },
                categoryId = form.categoryId.takeIf { !form.isTransfer },
            ),
        memo = (record.existing?.memo ?: Memo()).copy(note = form.note.trim()),
        occurredAt = record.occurredAt,
    )
}

internal fun Transaction.toForm(): TransactionForm =
    TransactionForm(
        type = movement.type,
        rupiahDigits = digitsOf(movement.amount),
        feeDigits = digitsOf(movement.feeAmount),
        route =
            FormRoute(
                walletId = routing.walletId,
                targetWalletId = routing.targetWalletId,
                categoryId = routing.categoryId,
            ),
        note = memo.note,
    )

internal fun TransactionType.categoryKind(): CategoryKind? =
    when (this) {
        TransactionType.EXPENSE -> CategoryKind.EXPENSE
        TransactionType.INCOME -> CategoryKind.INCOME
        else -> null
    }

private fun digitsOf(money: Money): String = if (money.isZero) "" else money.rupiah.toString()

internal suspend fun TransactionSources.rememberLastUsed(form: TransactionForm) {
    settings.update { settings ->
        settings.copy(lastUsed = settings.lastUsed.copy(walletId = form.walletId, transactionType = form.type))
    }
}
