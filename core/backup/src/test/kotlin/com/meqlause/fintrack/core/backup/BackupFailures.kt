package com.meqlause.fintrack.core.backup

import com.meqlause.fintrack.core.domain.backup.BackupException
import com.meqlause.fintrack.core.domain.backup.BackupFailure
import org.junit.Assert.fail

internal fun failureOf(block: () -> Unit): BackupFailure {
    try {
        block()
    } catch (error: BackupException) {
        return error.failure
    }
    fail("expected a BackupException")
    error("unreachable")
}
