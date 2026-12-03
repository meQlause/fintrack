package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.QuickEntryRepositoryContractTest

class FakeQuickEntryRepositoryTest : QuickEntryRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
