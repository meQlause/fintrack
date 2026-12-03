package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.domain.repository.QuickEntryRepository
import com.meqlause.fintrack.core.domain.usecase.SaveQuickEntryUseCase
import javax.inject.Inject

internal class EditShortcutDeps
    @Inject
    constructor(
        val quickEntries: QuickEntryRepository,
        val saveQuickEntry: SaveQuickEntryUseCase,
    )
