package com.meqlause.fintrack.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
internal fun AboutRoute(onBack: () -> Unit) {
    val context = LocalContext.current
    val version = remember(context) { readVersionName(context) }
    AboutScreen(version = version, onBack = onBack, onOpenPrivacyPolicy = { openPrivacyPolicy(context) })
}
