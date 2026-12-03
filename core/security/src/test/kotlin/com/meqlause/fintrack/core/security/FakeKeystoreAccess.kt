package com.meqlause.fintrack.core.security

import javax.crypto.SecretKey

internal class FakeKeystoreAccess : KeystoreAccess {
    private var storedKey: SecretKey? = null

    var createdKeyCount: Int = 0
        private set

    override fun findKey(): SecretKey? = storedKey

    override fun createKey(): SecretKey {
        createdKeyCount += 1
        return generateInMemoryAesKey().also { storedKey = it }
    }
}
