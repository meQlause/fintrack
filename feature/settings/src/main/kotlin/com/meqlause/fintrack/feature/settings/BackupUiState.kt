package com.meqlause.fintrack.feature.settings

import com.meqlause.fintrack.core.domain.backup.BackupFailure
import com.meqlause.fintrack.core.model.BackupSnapshot
import java.time.Instant
import java.time.LocalDate

private const val DEFAULT_REMINDER_DAYS = 7

internal sealed interface BackupStep {
    data object ExportPassword : BackupStep

    data class ImportPassword(
        val fileUri: String,
    ) : BackupStep

    data class ConfirmRestore(
        val snapshot: BackupSnapshot,
    ) : BackupStep

    data class CsvRange(
        val range: ClosedRange<LocalDate>,
        val today: LocalDate,
    ) : BackupStep

    data object ReminderDays : BackupStep
}

internal sealed interface BackupOutcome {
    data object Saved : BackupOutcome

    data object Restored : BackupOutcome

    data object CsvSaved : BackupOutcome

    data class Failed(
        val failure: BackupFailure,
    ) : BackupOutcome
}

internal data class BackupUiState(
    val step: BackupStep? = null,
    val outcome: BackupOutcome? = null,
    val busy: Boolean = false,
    val lastBackupAt: Instant? = null,
    val reminderDays: Int = DEFAULT_REMINDER_DAYS,
)
