package com.meqlause.fintrack.feature.dashboard

import com.meqlause.fintrack.core.model.QuickEntryId

public data class HomeEntryLinks(
    val onOpenHistory: () -> Unit = {},
    val onOpenInstalments: () -> Unit = {},
    val onOpenLoans: () -> Unit = {},
    val onNewShortcut: () -> Unit = {},
    val onEditShortcut: (QuickEntryId) -> Unit = {},
    val onApplyShortcut: (QuickEntryId) -> Unit = {},
)
