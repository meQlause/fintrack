package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.SettingsRepositoryContractTest

class FakeSettingsRepositoryTest : SettingsRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
