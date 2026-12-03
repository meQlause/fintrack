package com.meqlause.fintrack.feature.wallet

import com.meqlause.fintrack.core.model.Audit
import com.meqlause.fintrack.core.model.CreditTerms
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.Wallet
import com.meqlause.fintrack.core.model.WalletId
import com.meqlause.fintrack.core.model.WalletKind
import com.meqlause.fintrack.core.model.WalletProfile
import com.meqlause.fintrack.core.model.WalletStatus
import com.meqlause.fintrack.core.model.WalletTerms
import java.time.Instant

internal object WalletDraftMapper {
    fun newWallet(
        draft: WalletEditor,
        sortOrder: Int,
        currentTime: Instant,
    ): Wallet =
        Wallet(
            walletId = WalletId(0L),
            kind = kindOf(draft),
            terms = termsOf(draft),
            profile =
                WalletProfile(
                    name = draft.name.trim(),
                    appearance = WalletAppearance.forType(draft.type),
                    sortOrder = sortOrder,
                ),
            status = WalletStatus(isIncludedInTotal = draft.includeInTotal),
            audit = Audit(createdAt = currentTime, updatedAt = currentTime),
        )

    fun applyTo(
        wallet: Wallet,
        draft: WalletEditor,
        currentTime: Instant,
    ): Wallet =
        wallet.copy(
            kind = kindOf(draft),
            terms = termsOf(draft),
            profile = wallet.profile.copy(name = draft.name.trim()),
            status = wallet.status.copy(isIncludedInTotal = draft.includeInTotal),
            audit = wallet.audit.copy(updatedAt = currentTime),
        )

    fun nextSortOrder(existingWallets: List<Wallet>): Int =
        (existingWallets.maxOfOrNull { it.profile.sortOrder } ?: -1) + 1

    fun archived(
        wallet: Wallet,
        archived: Boolean,
        currentTime: Instant,
    ): Wallet =
        wallet.copy(
            status = wallet.status.copy(isArchived = archived),
            audit = wallet.audit.copy(updatedAt = currentTime),
        )

    private fun kindOf(draft: WalletEditor): WalletKind =
        WalletKind(
            type = draft.type,
            investKind = if (draft.isInvestment) draft.investKind else null,
        )

    private fun termsOf(draft: WalletEditor): WalletTerms =
        WalletTerms(
            initialBalance = Money(draft.initialBalance.toLongOrNull() ?: 0L),
            credit = creditOf(draft),
        )

    private fun creditOf(draft: WalletEditor): CreditTerms? {
        if (!draft.isCredit) return null
        return CreditTerms(
            creditLimit = Money(draft.creditLimit.toLongOrNull() ?: 0L),
            statementDay = draft.statementDay,
            dueDay = draft.dueDay,
        )
    }
}
