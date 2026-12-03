package com.meqlause.fintrack.security

import android.content.Context
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_STRONG
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_WEAK
import com.meqlause.fintrack.core.domain.security.BiometricAvailability

class DeviceBiometricAvailability(
    private val context: Context,
) : BiometricAvailability {
    override fun isSupported(): Boolean {
        val result = BiometricManager.from(context).canAuthenticate(BIOMETRIC_STRONG or BIOMETRIC_WEAK)
        return result == BiometricManager.BIOMETRIC_SUCCESS
    }
}
