package com.meqlause.fintrack.core.parser

import kotlinx.serialization.Serializable

@Serializable
internal data class FixtureExpectation(
    val kind: FixtureKind = FixtureKind.TRANSACTION,
    val amount: Long = 0L,
    val direction: String = "",
    val merchant: String = "",
    val reason: String = "",
)
