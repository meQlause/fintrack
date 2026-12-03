package com.meqlause.fintrack.feature.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.BackAction
import com.meqlause.fintrack.core.designsystem.component.FintrackButton
import com.meqlause.fintrack.core.designsystem.component.HeaderTitle
import com.meqlause.fintrack.core.designsystem.component.ScreenBackHeader
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenSizes
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme

@Composable
internal fun BatteryHelpScreen(
    optimisationIgnored: Boolean,
    guide: BatteryGuide,
    onOpenSettings: () -> Unit,
    onBack: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().background(FintrackTheme.colors.surfaces.background)) {
        BatteryHeader(onBack = onBack)
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = FintrackScreenSizes.screenGutter)
                    .padding(bottom = FintrackScreenSizes.screenBottom),
            verticalArrangement = Arrangement.spacedBy(FintrackTheme.spacing.small),
        ) {
            BatteryStatusText(optimisationIgnored = optimisationIgnored)
            Text(
                text = stringResource(R.string.battery_intro),
                style = FintrackTheme.typography.bodyLarge,
                color = FintrackTheme.colors.texts.onSurface,
            )
            FintrackButton(
                text = stringResource(R.string.battery_open_button),
                onClick = onOpenSettings,
            )
            BatteryGuideSteps(guide = guide)
        }
    }
}

@Composable
private fun BatteryHeader(onBack: () -> Unit) {
    ScreenBackHeader(
        title = HeaderTitle(text = stringResource(R.string.battery_title)),
        back = BackAction(label = stringResource(R.string.settings_back), onBack = onBack),
    )
}

@Composable
internal fun BatteryStatusText(optimisationIgnored: Boolean) {
    val label =
        if (optimisationIgnored) {
            R.string.battery_status_unrestricted
        } else {
            R.string.battery_status_restricted
        }
    Text(
        text = stringResource(label),
        style = FintrackTheme.typography.titleMedium,
        color = FintrackTheme.colors.texts.onSurface,
    )
}

@Composable
internal fun BatteryGuideSteps(guide: BatteryGuide) {
    Column(verticalArrangement = Arrangement.spacedBy(FintrackTheme.spacing.small)) {
        Text(
            text = stringResource(R.string.battery_steps_title, stringResource(guide.brand)),
            style = FintrackTheme.typography.labelLarge,
            color = FintrackTheme.colors.texts.onSurfaceVariant,
        )
        guide.steps.forEachIndexed { index, step ->
            Text(
                text = stringResource(R.string.battery_step_format, index + 1, stringResource(step)),
                style = FintrackTheme.typography.bodyLarge,
                color = FintrackTheme.colors.texts.onSurface,
            )
        }
    }
}
