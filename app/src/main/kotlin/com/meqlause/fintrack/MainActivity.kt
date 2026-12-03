package com.meqlause.fintrack

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import com.meqlause.fintrack.core.domain.repository.SettingsRepository
import com.meqlause.fintrack.lock.AppLockGate
import com.meqlause.fintrack.lock.applyHideFromRecents
import com.meqlause.fintrack.theme.AppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : FragmentActivity() {
    @Inject lateinit var appLockGate: AppLockGate

    @Inject lateinit var settings: SettingsRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycleScope.launch {
            settings.observe().map { it.security.hideFromRecents }.distinctUntilChanged().collect {
                window.applyHideFromRecents(it)
            }
        }
        setContent {
            AppTheme {
                FintrackApp(lockGate = appLockGate)
            }
        }
    }
}
