package com.meqlause.fintrack.core.ui.transaction

import com.meqlause.fintrack.core.designsystem.icon.IconLook
import com.meqlause.fintrack.core.model.Money
import com.meqlause.fintrack.core.model.TransactionType

data class TransactionRowParams(
    val look: IconLook,
    val title: String,
    val subtitle: String,
    val amount: Money,
    val type: TransactionType,
    val auto: Boolean = false,
)
