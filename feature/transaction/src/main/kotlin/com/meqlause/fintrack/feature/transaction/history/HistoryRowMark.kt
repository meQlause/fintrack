package com.meqlause.fintrack.feature.transaction.history

import com.meqlause.fintrack.core.model.Appearance

internal data class HistoryRowMark(
    val appearance: Appearance = Appearance("other", "gray"),
    val auto: Boolean = false,
)
