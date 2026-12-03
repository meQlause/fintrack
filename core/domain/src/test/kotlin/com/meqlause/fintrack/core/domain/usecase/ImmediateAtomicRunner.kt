package com.meqlause.fintrack.core.domain.usecase

import com.meqlause.fintrack.core.domain.port.AtomicRunner

internal class ImmediateAtomicRunner : AtomicRunner {
    override suspend fun <T> atomically(block: suspend () -> T): T = block()
}
