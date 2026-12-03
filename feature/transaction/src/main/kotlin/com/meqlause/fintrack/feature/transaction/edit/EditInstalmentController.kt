package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.domain.credit.InstalmentRequest
import com.meqlause.fintrack.core.domain.transaction.SaveTransactionResult
import com.meqlause.fintrack.core.domain.usecase.SaveInstalmentPurchaseUseCase
import com.meqlause.fintrack.core.domain.usecase.SaveTransactionUseCase
import javax.inject.Inject

internal class EditInstalmentController
    @Inject
    constructor(
        private val saveTransaction: SaveTransactionUseCase,
        private val saveInstalment: SaveInstalmentPurchaseUseCase,
    ) {
        suspend fun store(state: EditTransactionUiState): SaveTransactionResult {
            val draft = state.toDraft()
            val tenor = state.instalment.tenor
            return if (state.instalmentActive && tenor != null) {
                saveInstalment(draft, InstalmentRequest(tenor, state.instalment.feeAmount))
            } else {
                saveTransaction(draft)
            }
        }

        fun toggled(
            state: EditTransactionUiState,
            enabled: Boolean,
        ): EditTransactionUiState =
            state
                .withExtras { copy(instalment = instalment.copy(enabled = enabled)) }
                .withStatus { copy(errors = emptySet()) }

        fun tenorPicked(
            state: EditTransactionUiState,
            months: Int?,
        ): EditTransactionUiState {
            val instalment =
                if (months == null) {
                    state.instalment.copy(tenorDigits = "")
                } else {
                    state.instalment.copy(tenorDigits = months.toString())
                }
            val keypad = if (months == null) KeypadField.TENOR else state.keypadField
            return state
                .withExtras { copy(instalment = instalment) }
                .withStatus { copy(keypadField = keypad, openSheet = null, errors = emptySet()) }
        }
    }
