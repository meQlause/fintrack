package com.meqlause.fintrack.core.testing.contract

import assertk.assertThat
import assertk.assertions.isEmpty
import assertk.assertions.isEqualTo
import com.meqlause.fintrack.core.testing.data.aCategory
import com.meqlause.fintrack.core.testing.data.aQuickEntry
import com.meqlause.fintrack.core.testing.data.aWallet
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Test

abstract class QuickEntryRepositoryContractTest {
    private val fixture: RepositoryFixture by lazy { createFixture() }

    protected abstract fun createFixture(): RepositoryFixture

    @After
    fun closeFixture() {
        fixture.close()
    }

    @Test
    fun givenNoQuickEntriesWhenObservedThenTheListIsEmpty() =
        runTest {
            assertThat(fixture.quickEntries.observeAll().first()).isEmpty()
        }

    @Test
    fun givenShortcutWhenObservedThenEveryFieldIsKept() =
        runTest {
            val categoryId = fixture.categories.insert(aCategory())
            val walletId = fixture.wallets.insert(aWallet())
            val entry = aQuickEntry(categoryId, walletId, sortOrder = 1)

            val quickEntryId = fixture.quickEntries.insert(entry)

            assertThat(
                fixture.quickEntries.observeAll().first(),
            ).isEqualTo(listOf(entry.copy(quickEntryId = quickEntryId)))
        }

    @Test
    fun givenShortcutWhenUpdatedThenOnlyThatRowChanges() =
        runTest {
            val categoryId = fixture.categories.insert(aCategory())
            val walletId = fixture.wallets.insert(aWallet())
            val keptId = fixture.quickEntries.insert(aQuickEntry(categoryId, walletId, sortOrder = 0))
            val editedId = fixture.quickEntries.insert(aQuickEntry(categoryId, walletId, sortOrder = 1))
            val template = aQuickEntry(categoryId, walletId).template.copy(title = "Teh", note = "manis")

            fixture.quickEntries.update(
                aQuickEntry(categoryId, walletId, sortOrder = 1).copy(quickEntryId = editedId, template = template),
            )

            val stored = fixture.quickEntries.observeAll().first()
            assertThat(stored.map { it.quickEntryId }).isEqualTo(listOf(keptId, editedId))
            assertThat(stored.map { it.template.title }).isEqualTo(listOf("Kopi", "Teh"))
            assertThat(stored.map { it.template.note }).isEqualTo(listOf("tanpa gula", "manis"))
        }

    @Test
    fun givenShortcutsInsertedOutOfOrderWhenObservedThenSortOrderDecides() =
        runTest {
            val categoryId = fixture.categories.insert(aCategory())
            val walletId = fixture.wallets.insert(aWallet())
            fixture.quickEntries.insert(aQuickEntry(categoryId, walletId, sortOrder = 2))
            fixture.quickEntries.insert(aQuickEntry(categoryId, walletId, sortOrder = 1))

            val sortOrders =
                fixture.quickEntries
                    .observeAll()
                    .first()
                    .map { it.sortOrder }

            assertThat(sortOrders).isEqualTo(listOf(1, 2))
        }
}
