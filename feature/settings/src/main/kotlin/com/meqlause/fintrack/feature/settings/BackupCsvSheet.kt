package com.meqlause.fintrack.feature.settings

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.ScreenPrimaryButton
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.picker.CalendarSpec
import com.meqlause.fintrack.core.ui.picker.DateCalendarDrawer
import com.meqlause.fintrack.core.ui.picker.DateRangePick
import com.meqlause.fintrack.core.ui.picker.PickerActions
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val RANGE_DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.forLanguageTag("id"))

// FR-113: the CSV range on the standard calendar; two taps pick the start and the end, then "Simpan" confirms
@Composable
internal fun BackupCsvSheet(
    step: BackupStep.CsvRange,
    onConfirm: (ClosedRange<LocalDate>) -> Unit,
    onDismiss: () -> Unit,
) {
    var pick by remember { mutableStateOf(DateRangePick.from(step.range)) }
    val spec =
        CalendarSpec(
            title = stringResource(R.string.backup_csv_title),
            today = step.today,
            first = pick.start,
            last = pick.finish ?: pick.start,
        )
    DateCalendarDrawer(
        spec = spec,
        actions = PickerActions(onPick = { pick = pick.tapped(it) }, onClose = onDismiss),
        footer = { CsvFooter(pick = pick, onConfirm = onConfirm) },
    )
}

// FR-113: the chosen range, the unencrypted warning and "Simpan" once both ends are picked
@Composable
private fun CsvFooter(
    pick: DateRangePick,
    onConfirm: (ClosedRange<LocalDate>) -> Unit,
) {
    val range = pick.toRange()
    Text(
        text = rangeSummary(pick),
        style = FintrackScreenText.label(),
        color = FintrackTheme.colors.texts.onSurfaceVariant,
        modifier = Modifier.padding(top = FintrackTheme.spacing.large),
    )
    Text(
        text = stringResource(R.string.backup_csv_warning),
        style = FintrackScreenText.label(),
        color = FintrackTheme.colors.texts.faint,
        modifier = Modifier.padding(vertical = FintrackTheme.spacing.small),
    )
    if (range != null) {
        ScreenPrimaryButton(text = stringResource(R.string.backup_csv_action), onClick = { onConfirm(range) })
    }
}

// FR-113: "1 Nov 2026 sampai 30 Nov 2026", or the hint to pick the end once only the start is set
@Composable
private fun rangeSummary(pick: DateRangePick): String =
    pick.finish?.let { stringResource(R.string.backup_csv_range, pick.start.format(RANGE_DATE), it.format(RANGE_DATE)) }
        ?: stringResource(R.string.backup_csv_choose_end, pick.start.format(RANGE_DATE))
