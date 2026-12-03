package com.meqlause.fintrack.core.testing.contract

import assertk.assertThat
import assertk.assertions.isEmpty
import assertk.assertions.isEqualTo
import com.meqlause.fintrack.core.model.LoanDirection
import com.meqlause.fintrack.core.model.LoanStatus
import com.meqlause.fintrack.core.testing.data.aLoan
import com.meqlause.fintrack.core.testing.data.anInstant
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Test

abstract class LoanRepositoryContractTest {
    private val fixture: RepositoryFixture by lazy { createFixture() }

    protected abstract fun createFixture(): RepositoryFixture

    @After
    fun closeFixture() {
        fixture.close()
    }

    @Test
    fun givenNoLoansWhenObservedThenTheListIsEmpty() =
        runTest {
            assertThat(fixture.loans.observeAll().first()).isEmpty()
        }

    @Test
    fun givenOpenLoanWithDueDateWhenObservedThenTheAgreementIsKept() =
        runTest {
            val loan =
                aLoan(personName = "Sari").let {
                    it.copy(
                        agreement =
                            it.agreement.copy(
                                dueDate = anInstant(offsetMillis = 86_400_000L),
                                note = "Pinjam motor",
                            ),
                    )
                }

            val loanId = fixture.loans.insert(loan)

            assertThat(fixture.loans.observeAll().first()).isEqualTo(listOf(loan.copy(loanId = loanId)))
        }

    @Test
    fun givenSettledBorrowedLoanWhenObservedThenStatusAndClosedAtAreKept() =
        runTest {
            val loan =
                aLoan(direction = LoanDirection.BORROWED).let {
                    it.copy(status = LoanStatus.SETTLED, closedAt = anInstant(offsetMillis = 7_000L))
                }

            val loanId = fixture.loans.insert(loan)

            assertThat(fixture.loans.observeAll().first()).isEqualTo(listOf(loan.copy(loanId = loanId)))
        }
}
