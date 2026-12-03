package com.meqlause.fintrack.feature.transaction.shortcut.navigation

import kotlinx.serialization.Serializable

@Serializable
public data class ShortcutFormDestination(
    public val quickEntryId: Long? = null,
)
