package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.CategoryRepositoryContractTest

class FakeCategoryRepositoryTest : CategoryRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
