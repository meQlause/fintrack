package com.meqlause.fintrack.core.testing.contract

import assertk.assertThat
import assertk.assertions.hasSize
import assertk.assertions.isEmpty
import assertk.assertions.isEqualTo
import assertk.assertions.isNotNull
import com.meqlause.fintrack.core.testing.data.aCategory
import com.meqlause.fintrack.core.testing.data.aMerchantRule
import com.meqlause.fintrack.core.testing.data.aWallet
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Test

abstract class MerchantRuleRepositoryContractTest {
    private val fixture: RepositoryFixture by lazy { createFixture() }

    protected abstract fun createFixture(): RepositoryFixture

    @After
    fun closeFixture() {
        fixture.close()
    }

    @Test
    fun givenNoMerchantRulesWhenObservedThenTheListIsEmpty() =
        runTest {
            assertThat(fixture.merchantRules.observeAll().first()).isEmpty()
        }

    @Test
    fun givenRuleWithAWalletWhenObservedThenEveryFieldIsKept() =
        runTest {
            val walletId = fixture.wallets.insert(aWallet())
            val categoryId = fixture.categories.insert(aCategory())
            val rule = aMerchantRule("indomaret", categoryId, walletId)

            val merchantRuleId = fixture.merchantRules.insert(rule)

            assertThat(
                fixture.merchantRules.observeAll().first(),
            ).isEqualTo(listOf(rule.copy(merchantRuleId = merchantRuleId)))
        }

    @Test
    fun givenRuleWithoutAWalletWhenObservedThenTheWalletStaysEmpty() =
        runTest {
            val categoryId = fixture.categories.insert(aCategory())
            val rule = aMerchantRule("alfamart", categoryId, walletId = null)

            val merchantRuleId = fixture.merchantRules.insert(rule)

            assertThat(
                fixture.merchantRules.observeAll().first(),
            ).isEqualTo(listOf(rule.copy(merchantRuleId = merchantRuleId)))
        }

    @Test
    fun givenRuleForAMerchantKeyWhenASecondOneIsInsertedThenItIsRejected() =
        runTest {
            val categoryId = fixture.categories.insert(aCategory())
            fixture.merchantRules.insert(aMerchantRule("kopi kenangan", categoryId))

            val failure =
                runCatching { fixture.merchantRules.insert(aMerchantRule("kopi kenangan", categoryId)) }
                    .exceptionOrNull()

            assertThat(failure).isNotNull()
            assertThat(fixture.merchantRules.observeAll().first()).hasSize(1)
        }

    @Test
    fun givenRulesInsertedOutOfOrderWhenObservedThenMerchantKeyDecides() =
        runTest {
            val categoryId = fixture.categories.insert(aCategory())
            fixture.merchantRules.insert(aMerchantRule("warung", categoryId))
            fixture.merchantRules.insert(aMerchantRule("alfamart", categoryId))

            val keys =
                fixture.merchantRules
                    .observeAll()
                    .first()
                    .map { it.merchantKey }

            assertThat(keys).isEqualTo(listOf("alfamart", "warung"))
        }
}
