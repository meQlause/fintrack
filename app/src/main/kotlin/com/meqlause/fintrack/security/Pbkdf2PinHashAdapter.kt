package com.meqlause.fintrack.security

import com.meqlause.fintrack.core.domain.security.PinHasher
import com.meqlause.fintrack.core.security.Pbkdf2PinHasher

internal class Pbkdf2PinHashAdapter(
    private val hasher: Pbkdf2PinHasher,
) : PinHasher {
    override fun newSalt(): String = hasher.newSalt()

    override fun hash(
        digits: String,
        salt: String,
    ): String = hasher.hash(digits, salt)

    override fun matches(
        digits: String,
        salt: String,
        expectedHash: String,
    ): Boolean = hasher.matches(digits, salt, expectedHash)
}
