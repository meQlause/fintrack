package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.designsystem.component.UndoWindow
import com.meqlause.fintrack.core.domain.quickentry.QuickEntryResult
import com.meqlause.fintrack.core.domain.repository.QuickEntryRepository
import com.meqlause.fintrack.core.domain.usecase.SaveQuickEntryUseCase
import com.meqlause.fintrack.core.model.QuickEntry
import com.meqlause.fintrack.core.model.QuickEntryId
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant

internal class EditShortcutController(
    private val quickEntries: QuickEntryRepository,
    private val saveQuickEntry: SaveQuickEntryUseCase,
    private val state: MutableStateFlow<EditTransactionUiState>,
    private val scope: CoroutineScope,
) {
    private var undoJob: Job? = null

    fun observe(): Flow<List<QuickEntry>> = quickEntries.observeAll()

    fun handle(event: EditTransactionEvent): Boolean {
        when (event) {
            is EditTransactionEvent.ShortcutPicked -> {
                pick(event.quickEntryId)
            }

            is EditTransactionEvent.ShortcutDeleted -> {
                delete(event.quickEntryId)
            }

            EditTransactionEvent.ShortcutRestored -> {
                restore()
            }

            is EditTransactionEvent.ShortcutToggled -> {
                state.update { it.withShortcuts { copy(keepAsShortcut = event.keep) } }
            }

            is EditTransactionEvent.ShortcutNameChanged -> {
                state.update { it.withShortcuts { copy(shortcutName = event.name, shortcutErrors = emptySet()) } }
            }

            else -> {
                return false
            }
        }
        return true
    }

    suspend fun find(quickEntryId: Long): QuickEntry? =
        quickEntries.observeAll().first().firstOrNull { it.quickEntryId.value == quickEntryId }

    fun pick(quickEntryId: QuickEntryId) {
        val entry = state.value.shortcuts.firstOrNull { it.quickEntryId == quickEntryId } ?: return
        state.update {
            it
                .copy(form = entry.toForm())
                .withStatus { copy(openSheet = null, errors = emptySet()) }
                .withShortcuts { copy(appliedShortcut = true, keepAsShortcut = false, shortcutName = "") }
        }
    }

    fun delete(quickEntryId: QuickEntryId) {
        val entry = state.value.shortcuts.firstOrNull { it.quickEntryId == quickEntryId } ?: return
        scope.launch { quickEntries.delete(quickEntryId) }
        state.update { it.withShortcuts { copy(removedShortcut = entry) } }
        undoJob?.cancel()
        undoJob =
            scope.launch {
                delay(UndoWindow.MILLIS)
                state.update { it.withShortcuts { copy(removedShortcut = null) } }
            }
    }

    fun restore() {
        val entry = state.value.removedShortcut ?: return
        undoJob?.cancel()
        state.update { it.withShortcuts { copy(removedShortcut = null) } }
        scope.launch { quickEntries.insert(entry) }
    }

    suspend fun storeIfKept(
        current: EditTransactionUiState,
        currentTime: Instant,
    ): Boolean {
        val draft = current.toShortcut(currentTime) ?: return true
        return when (val result = saveQuickEntry(draft)) {
            is QuickEntryResult.Saved -> {
                true
            }

            is QuickEntryResult.Rejected -> {
                state.update { it.withShortcuts { copy(shortcutErrors = result.errors) } }
                false
            }
        }
    }
}
