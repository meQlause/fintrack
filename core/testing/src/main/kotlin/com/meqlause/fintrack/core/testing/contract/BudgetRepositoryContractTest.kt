package com.meqlause.fintrack.core.testing.contract

import assertk.assertThat
import assertk.assertions.hasSize
import assertk.assertions.isEmpty
import assertk.assertions.isEqualTo
import assertk.assertions.isNotNull
import com.meqlause.fintrack.core.testing.data.aBudget
import com.meqlause.fintrack.core.testing.data.aCategory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Test

abstract class BudgetRepositoryContractTest {
    private val fixture: RepositoryFixture by lazy { createFixture() }

    protected abstract fun createFixture(): RepositoryFixture

    @After
    fun closeFixture() {
        fixture.close()
    }

    @Test
    fun givenNoBudgetsWhenObservedThenTheListIsEmpty() =
        runTest {
            assertThat(fixture.budgets.observeAll().first()).isEmpty()
        }

    @Test
    fun givenCategoryBudgetWhenObservedThenEveryFieldIsKept() =
        runTest {
            val categoryId = fixture.categories.insert(aCategory())
            val budget = aBudget(categoryId)

            val budgetId = fixture.budgets.insert(budget)

            assertThat(fixture.budgets.observeAll().first()).isEqualTo(listOf(budget.copy(budgetId = budgetId)))
        }

    @Test
    fun givenTwoOverallBudgetsWhenObservedThenBothAreKept() =
        runTest {
            fixture.budgets.insert(aBudget(categoryId = null, limit = 500_000L))
            fixture.budgets.insert(aBudget(categoryId = null, limit = 900_000L))

            assertThat(fixture.budgets.observeAll().first()).hasSize(2)
        }

    @Test
    fun givenBudgetForACategoryWhenASecondOneIsInsertedThenItIsRejected() =
        runTest {
            val categoryId = fixture.categories.insert(aCategory())
            fixture.budgets.insert(aBudget(categoryId))

            val failure = runCatching { fixture.budgets.insert(aBudget(categoryId)) }.exceptionOrNull()

            assertThat(failure).isNotNull()
            assertThat(fixture.budgets.observeAll().first()).hasSize(1)
        }
}
