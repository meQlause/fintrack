package com.meqlause.fintrack.core.testing.security

import com.meqlause.fintrack.core.domain.security.BiometricAvailability

public class FakeBiometricAvailability(
    private val supported: Boolean = true,
) : BiometricAvailability {
    override fun isSupported(): Boolean = supported
}
