package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.domain.loan.LoanDraft
import com.meqlause.fintrack.core.domain.loan.LoanSchedule
import com.meqlause.fintrack.core.domain.transaction.SaveTransactionResult
import com.meqlause.fintrack.core.domain.usecase.SaveLoanUseCase
import javax.inject.Inject

private const val MAX_PERSON_LENGTH = 40

internal class EditLoanController
    @Inject
    constructor(
        private val saveLoan: SaveLoanUseCase,
    ) {
        suspend fun store(state: EditTransactionUiState): SaveTransactionResult {
            val loan = requireNotNull(state.loan) { "the Pinjaman tab is open" }
            val draft =
                LoanDraft(
                    direction = loan.direction,
                    personName = loan.personName,
                    principal = state.form.amount,
                    walletId = state.form.walletId,
                    schedule = LoanSchedule(startDate = state.record.occurredAt, dueDate = loan.dueDate),
                    note = state.form.note,
                )
            return saveLoan(draft)
        }

        fun reduce(
            state: EditTransactionUiState,
            change: LoanChange,
        ): EditTransactionUiState =
            when (change) {
                LoanChange.TabSelected -> {
                    state
                        .withExtras { copy(loan = loan ?: LoanForm()) }
                        .withStatus { copy(openSheet = null, errors = emptySet()) }
                }

                is LoanChange.DirectionPicked -> {
                    state.withLoan { it.copy(direction = change.direction) }
                }

                is LoanChange.PersonChanged -> {
                    state.withLoan {
                        it.copy(
                            personName = change.name.take(MAX_PERSON_LENGTH),
                        )
                    }
                }

                is LoanChange.DuePicked -> {
                    dueChosen(state, change)
                }
            }

        private fun dueChosen(
            state: EditTransactionUiState,
            change: LoanChange.DuePicked,
        ): EditTransactionUiState =
            state.withLoan { it.copy(dueDate = change.dueOn) }.withStatus { copy(openSheet = null) }

        private fun EditTransactionUiState.withLoan(transform: (LoanForm) -> LoanForm): EditTransactionUiState =
            withExtras { copy(loan = transform(loan ?: LoanForm())) }.withStatus { copy(errors = emptySet()) }
    }
