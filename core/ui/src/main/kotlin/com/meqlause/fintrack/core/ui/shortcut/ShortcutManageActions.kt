package com.meqlause.fintrack.core.ui.shortcut

import com.meqlause.fintrack.core.model.QuickEntryId

public data class ShortcutManageActions(
    public val onDelete: (QuickEntryId) -> Unit,
    public val onNew: (() -> Unit)? = null,
    public val onEdit: ((QuickEntryId) -> Unit)? = null,
)
