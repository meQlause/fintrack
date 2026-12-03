package com.meqlause.fintrack.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import java.time.LocalDate

private val previewState =
    SettingsUiState(
        period = PeriodPick(today = LocalDate.parse("2026-12-03")),
        pinEnabled = true,
        biometric = BiometricState(supported = true),
    )

@Preview(name = "Settings light", showBackground = true, widthDp = 390, heightDp = 1200)
@Composable
internal fun SettingsLightPreview() {
    FintrackTheme(darkTheme = false) {
        SettingsScreen(state = previewState, callbacks = SettingsCallbacks(), version = "0.1")
    }
}

@Preview(name = "Settings dark", showBackground = true, widthDp = 390, heightDp = 1200)
@Composable
internal fun SettingsDarkPreview() {
    FintrackTheme(darkTheme = true) {
        SettingsScreen(state = previewState, callbacks = SettingsCallbacks(), version = "0.1")
    }
}

@Preview(name = "Settings font 200", showBackground = true, fontScale = 2f)
@Composable
internal fun SettingsFontScalePreview() {
    SettingsLightPreview()
}
