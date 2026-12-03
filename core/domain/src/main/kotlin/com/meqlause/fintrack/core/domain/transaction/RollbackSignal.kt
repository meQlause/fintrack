package com.meqlause.fintrack.core.domain.transaction

internal class RollbackSignal(
    val result: SaveTransactionResult.Rejected,
) : RuntimeException()
