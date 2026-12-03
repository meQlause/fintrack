package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.domain.port.AtomicRunner

public class PassthroughAtomicRunner : AtomicRunner {
    override suspend fun <T> atomically(block: suspend () -> T): T = block()
}
