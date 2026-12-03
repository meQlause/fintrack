package com.meqlause.fintrack.core.domain.credit

import com.meqlause.fintrack.core.model.Money

/** BR-033: the amounts that make up one statement; the derived values follow the spec formulas. */
public data class StatementAmounts(
    public val outstanding: Money,
    public val unbilledInstalments: Money,
    public val paidSinceCutoff: Money,
) {
    public val statementAmount: Money
        get() = outstanding - unbilledInstalments

    public val remainingDue: Money
        get() = Money(maxOf(0L, statementAmount.rupiah - paidSinceCutoff.rupiah))

    public val isPartiallyPaid: Boolean
        get() = paidSinceCutoff.rupiah > 0L && !remainingDue.isZero
}
