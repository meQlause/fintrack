package com.meqlause.fintrack.core.ui.picker

import java.time.LocalDate

data class CalendarActions(
    val onTap: (LocalDate) -> Unit,
    val onSave: () -> Unit,
    val onClose: () -> Unit,
)
