package com.meqlause.fintrack.core.parser

import kotlinx.serialization.Serializable

@Serializable
internal enum class FixtureKind {
    TRANSACTION,
    IGNORED,
}
