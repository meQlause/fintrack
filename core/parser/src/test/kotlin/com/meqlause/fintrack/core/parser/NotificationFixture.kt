package com.meqlause.fintrack.core.parser

import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@Serializable
internal data class NotificationFixture(
    val text: String = "",
    val expected: FixtureExpectation = FixtureExpectation(),
    @Transient val source: String = "",
) {
    override fun toString(): String = source
}
