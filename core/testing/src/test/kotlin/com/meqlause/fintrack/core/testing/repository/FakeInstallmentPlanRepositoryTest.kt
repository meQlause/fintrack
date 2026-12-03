package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.InstallmentPlanRepositoryContractTest

class FakeInstallmentPlanRepositoryTest : InstallmentPlanRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
