package com.meqlause.fintrack.core.backup

import com.meqlause.fintrack.core.model.BackupSnapshot

internal object BackupValidator {
    private const val MAX_PERIOD_START_DAY = 28

    fun validate(snapshot: BackupSnapshot) {
        val refs = BackupIds(snapshot)
        LedgerRules.validate(snapshot.ledger, refs)
        AdjunctRules.validate(snapshot.adjunct, refs)
        BackupChecks.ensure(snapshot.preferences.periodStartDay in 1..MAX_PERIOD_START_DAY)
        BackupChecks.ensure(snapshot.backupReminderDays >= 0)
    }
}
