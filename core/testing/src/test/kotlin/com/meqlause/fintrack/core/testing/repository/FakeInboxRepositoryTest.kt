package com.meqlause.fintrack.core.testing.repository

import com.meqlause.fintrack.core.testing.contract.InboxRepositoryContractTest

class FakeInboxRepositoryTest : InboxRepositoryContractTest() {
    override fun createFixture() = FakeRepositoryFixture()
}
