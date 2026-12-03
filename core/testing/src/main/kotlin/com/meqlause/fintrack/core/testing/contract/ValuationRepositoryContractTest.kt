package com.meqlause.fintrack.core.testing.contract

import assertk.assertThat
import assertk.assertions.isEmpty
import assertk.assertions.isEqualTo
import com.meqlause.fintrack.core.testing.data.aValuation
import com.meqlause.fintrack.core.testing.data.aWallet
import com.meqlause.fintrack.core.testing.data.anInstant
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Test

abstract class ValuationRepositoryContractTest {
    private val fixture: RepositoryFixture by lazy { createFixture() }

    protected abstract fun createFixture(): RepositoryFixture

    @After
    fun closeFixture() {
        fixture.close()
    }

    @Test
    fun givenNoValuationsWhenObservedThenTheListIsEmpty() =
        runTest {
            assertThat(fixture.valuations.observeAll().first()).isEmpty()
        }

    @Test
    fun givenValuationOfAnInvestmentWalletWhenObservedThenEveryFieldIsKept() =
        runTest {
            val walletId = fixture.wallets.insert(aWallet(name = "Reksa dana"))
            val valuation = aValuation(walletId)

            val valuationId = fixture.valuations.insert(valuation)

            assertThat(
                fixture.valuations.observeAll().first(),
            ).isEqualTo(listOf(valuation.copy(valuationId = valuationId)))
        }

    @Test
    fun givenValuationsInsertedOutOfOrderWhenObservedThenValuedAtDecides() =
        runTest {
            val walletId = fixture.wallets.insert(aWallet(name = "Emas"))
            fixture.valuations.insert(aValuation(walletId, valuedAt = anInstant(offsetMillis = 2_000L)))
            fixture.valuations.insert(aValuation(walletId, valuedAt = anInstant(offsetMillis = 1_000L)))

            val valuedAt =
                fixture.valuations
                    .observeAll()
                    .first()
                    .map { it.valuedAt }

            assertThat(valuedAt).isEqualTo(listOf(anInstant(offsetMillis = 1_000L), anInstant(offsetMillis = 2_000L)))
        }
}
