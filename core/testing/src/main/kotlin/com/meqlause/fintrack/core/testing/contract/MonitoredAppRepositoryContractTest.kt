package com.meqlause.fintrack.core.testing.contract

import assertk.assertThat
import assertk.assertions.hasSize
import assertk.assertions.isEmpty
import assertk.assertions.isEqualTo
import assertk.assertions.isNotNull
import com.meqlause.fintrack.core.testing.data.aMonitoredApp
import com.meqlause.fintrack.core.testing.data.aWallet
import com.meqlause.fintrack.core.testing.data.anInstant
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Test

abstract class MonitoredAppRepositoryContractTest {
    private val fixture: RepositoryFixture by lazy { createFixture() }

    protected abstract fun createFixture(): RepositoryFixture

    @After
    fun closeFixture() {
        fixture.close()
    }

    @Test
    fun givenNoMonitoredAppsWhenObservedThenTheListIsEmpty() =
        runTest {
            assertThat(fixture.monitoredApps.observeAll().first()).isEmpty()
        }

    @Test
    fun givenAppWithDefaultWalletWhenObservedThenEveryFieldIsKept() =
        runTest {
            val walletId = fixture.wallets.insert(aWallet())
            val monitored =
                aMonitoredApp(
                    "com.example.bank",
                    walletId,
                ).copy(lastNotificationAt = anInstant(offsetMillis = 5_000L))

            fixture.monitoredApps.insert(monitored)

            assertThat(fixture.monitoredApps.observeAll().first()).isEqualTo(listOf(monitored))
        }

    @Test
    fun givenAppRegisteredWhenTheSamePackageIsInsertedAgainThenItIsRejected() =
        runTest {
            fixture.monitoredApps.insert(aMonitoredApp("com.example.wallet"))

            val failure =
                runCatching { fixture.monitoredApps.insert(aMonitoredApp("com.example.wallet")) }
                    .exceptionOrNull()

            assertThat(failure).isNotNull()
            assertThat(fixture.monitoredApps.observeAll().first()).hasSize(1)
        }

    @Test
    fun givenAppsInsertedOutOfOrderWhenObservedThenPackageNameDecides() =
        runTest {
            fixture.monitoredApps.insert(aMonitoredApp("com.example.zeta"))
            fixture.monitoredApps.insert(aMonitoredApp("com.example.alpha"))

            val packages =
                fixture.monitoredApps
                    .observeAll()
                    .first()
                    .map { it.packageName }

            assertThat(packages).isEqualTo(listOf("com.example.alpha", "com.example.zeta"))
        }
}
