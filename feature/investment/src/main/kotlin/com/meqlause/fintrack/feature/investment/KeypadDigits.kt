package com.meqlause.fintrack.feature.investment

import com.meqlause.fintrack.core.model.Money

internal object KeypadDigits {
    private const val MAX_DIGITS = 12

    fun append(
        digits: String,
        digit: String,
    ): String = if (digits == "0") digit.take(MAX_DIGITS) else (digits + digit).take(MAX_DIGITS)

    fun backspace(digits: String): String = digits.dropLast(1)

    fun toMoney(digits: String): Money = Money(digits.toLongOrNull() ?: 0L)
}
