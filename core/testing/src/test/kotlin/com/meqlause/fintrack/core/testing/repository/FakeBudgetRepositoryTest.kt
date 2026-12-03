package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.BudgetRepositoryContractTest

class FakeBudgetRepositoryTest : BudgetRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
