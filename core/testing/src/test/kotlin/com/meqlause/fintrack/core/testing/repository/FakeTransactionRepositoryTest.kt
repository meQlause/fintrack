package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.TransactionRepositoryContractTest

class FakeTransactionRepositoryTest : TransactionRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
