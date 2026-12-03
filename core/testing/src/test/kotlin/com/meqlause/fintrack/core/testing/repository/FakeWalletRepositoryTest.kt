package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.WalletRepositoryContractTest

class FakeWalletRepositoryTest : WalletRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
