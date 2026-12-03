package com.meqlause.fintrack.feature.wallet

import com.meqlause.fintrack.core.domain.validation.WalletNameError
import com.meqlause.fintrack.core.model.InvestKind
import com.meqlause.fintrack.core.model.Wallet
import com.meqlause.fintrack.core.model.WalletId
import com.meqlause.fintrack.core.model.WalletType

internal data class WalletEditor(
    val identity: EditorIdentity,
    val kind: EditorKind,
    val money: EditorMoney,
    val days: EditorDays,
    val errors: EditorErrors = EditorErrors(),
) {
    val walletId: WalletId? get() = identity.walletId
    val name: String get() = identity.name
    val isArchived: Boolean get() = identity.isArchived
    val type: WalletType get() = kind.type
    val investKind: InvestKind get() = kind.investKind
    val initialBalance: String get() = money.initialBalance
    val includeInTotal: Boolean get() = money.includeInTotal
    val creditLimit: String get() = money.creditLimit
    val statementDay: Int get() = days.statementDay
    val dueDay: Int get() = days.dueDay
    val nameError: WalletNameError? get() = errors.nameError
    val limitError: Boolean get() = errors.limitError

    val isCredit: Boolean
        get() = type == WalletType.CREDIT_CARD || type == WalletType.PAYLATER

    val isInvestment: Boolean
        get() = type == WalletType.INVESTMENT

    fun withName(text: String): WalletEditor =
        copy(identity = identity.copy(name = text), errors = errors.copy(nameError = null))

    fun withInitialBalance(typed: String): WalletEditor = copy(money = money.copy(initialBalance = digitsOnly(typed)))

    fun withCreditLimit(typed: String): WalletEditor =
        copy(money = money.copy(creditLimit = digitsOnly(typed)), errors = errors.copy(limitError = false))

    fun withIncludeInTotal(include: Boolean): WalletEditor = copy(money = money.copy(includeInTotal = include))

    fun withType(picked: WalletType): WalletEditor = copy(kind = kind.copy(type = picked))

    fun withInvestKind(picked: InvestKind): WalletEditor = copy(kind = kind.copy(investKind = picked))

    fun withDay(
        picker: WalletPicker?,
        pickedDay: Int,
    ): WalletEditor =
        when (picker) {
            WalletPicker.STATEMENT_DAY -> copy(days = days.copy(statementDay = pickedDay))
            WalletPicker.DUE_DAY -> copy(days = days.copy(dueDay = pickedDay))
            else -> this
        }

    fun withErrors(
        nameProblem: WalletNameError?,
        limitProblem: Boolean,
    ): WalletEditor = copy(errors = EditorErrors(nameError = nameProblem, limitError = limitProblem))

    companion object {
        private const val DEFAULT_STATEMENT_DAY = 25
        private const val DEFAULT_DUE_DAY = 10
        private const val MAX_DIGITS = 12

        private fun digitsOnly(typed: String): String = typed.filter { it.isDigit() }.take(MAX_DIGITS)

        fun forNew(): WalletEditor =
            WalletEditor(
                identity = EditorIdentity(walletId = null, name = "", isArchived = false),
                kind = EditorKind(type = WalletType.CASH, investKind = InvestKind.MUTUAL_FUND),
                money = EditorMoney(initialBalance = "", includeInTotal = true, creditLimit = ""),
                days = EditorDays(statementDay = DEFAULT_STATEMENT_DAY, dueDay = DEFAULT_DUE_DAY),
            )

        fun forWallet(item: WalletItem): WalletEditor {
            val wallet = item.wallet
            val credit = wallet.terms.credit
            return WalletEditor(
                identity = EditorIdentity(wallet.walletId, wallet.profile.name, wallet.status.isArchived),
                kind = EditorKind(wallet.kind.type, wallet.kind.investKind ?: InvestKind.MUTUAL_FUND),
                money = moneyOf(wallet),
                days = EditorDays(credit?.statementDay ?: DEFAULT_STATEMENT_DAY, credit?.dueDay ?: DEFAULT_DUE_DAY),
            )
        }

        private fun moneyOf(wallet: Wallet): EditorMoney =
            EditorMoney(
                initialBalance =
                    wallet.terms.initialBalance.rupiah
                        .toString(),
                includeInTotal = wallet.status.isIncludedInTotal,
                creditLimit =
                    wallet.terms.credit
                        ?.creditLimit
                        ?.rupiah
                        ?.toString()
                        .orEmpty(),
            )
    }
}

internal data class EditorIdentity(
    val walletId: WalletId?,
    val name: String,
    val isArchived: Boolean,
)

internal data class EditorKind(
    val type: WalletType,
    val investKind: InvestKind,
)

internal data class EditorMoney(
    val initialBalance: String,
    val includeInTotal: Boolean,
    val creditLimit: String,
)

internal data class EditorDays(
    val statementDay: Int,
    val dueDay: Int,
)

internal data class EditorErrors(
    val nameError: WalletNameError? = null,
    val limitError: Boolean = false,
)
