package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.MerchantRuleRepositoryContractTest

class FakeMerchantRuleRepositoryTest : MerchantRuleRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
