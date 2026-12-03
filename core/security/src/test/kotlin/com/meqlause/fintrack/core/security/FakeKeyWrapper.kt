package com.meqlause.fintrack.core.security

import javax.crypto.KeyGenerator
import javax.crypto.SecretKey

internal class FakeKeyWrapper : KeyWrapper by AesGcmKeyWrapper(generateInMemoryAesKey())

internal fun generateInMemoryAesKey(): SecretKey =
    KeyGenerator
        .getInstance("AES")
        .apply {
            init(AES_KEY_BITS)
        }.generateKey()

private const val AES_KEY_BITS = 256
