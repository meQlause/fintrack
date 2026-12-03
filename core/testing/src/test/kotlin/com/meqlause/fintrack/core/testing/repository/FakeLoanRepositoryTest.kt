package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.LoanRepositoryContractTest

class FakeLoanRepositoryTest : LoanRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
