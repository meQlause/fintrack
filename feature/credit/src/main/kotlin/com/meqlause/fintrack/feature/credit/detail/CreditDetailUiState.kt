package com.meqlause.fintrack.feature.credit.detail

import com.meqlause.fintrack.core.domain.credit.StatementSummary
import com.meqlause.fintrack.core.model.CreditTerms
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.WalletType
import com.meqlause.fintrack.feature.credit.instalment.InstalmentRow
import java.time.LocalDate

internal sealed interface CreditDetailUiState {
    data object Loading : CreditDetailUiState

    data object Missing : CreditDetailUiState

    data class Success(
        val identity: CreditIdentity,
        val figures: CreditFigures,
        val today: LocalDate,
        val payment: PayState,
        val picker: CreditDay?,
        val instalments: List<InstalmentRow> = emptyList(),
    ) : CreditDetailUiState {
        val name: String get() = identity.name
        val type: WalletType get() = identity.type
        val terms: CreditTerms get() = figures.terms
        val statement: StatementSummary get() = figures.statement
        val outstanding: Money get() = figures.outstanding
        val availableLimit: Money get() = figures.availableLimit
        val sources: List<PaySource> get() = payment.sources
        val payDraft: PayDraft? get() = payment.payDraft
    }
}

internal data class CreditIdentity(
    val name: String,
    val type: WalletType,
)

internal data class CreditFigures(
    val terms: CreditTerms,
    val statement: StatementSummary,
    val outstanding: Money,
    val availableLimit: Money,
)

internal data class PayState(
    val sources: List<PaySource>,
    val payDraft: PayDraft?,
)
