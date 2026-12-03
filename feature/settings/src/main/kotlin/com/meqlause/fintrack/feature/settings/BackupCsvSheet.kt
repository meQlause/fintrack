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
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.ui.picker.CalendarActions
import com.meqlause.fintrack.core.ui.picker.CalendarSpec
import com.meqlause.fintrack.core.ui.picker.DateCalendarDrawer
import com.meqlause.fintrack.core.ui.picker.DateRangePick
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val RANGE_DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.forLanguageTag("id"))

@Composable
internal fun BackupCsvSheet(
    step: BackupStep.CsvRange,
    onConfirm: (ClosedRange<LocalDate>) -> Unit,
    onDismiss: () -> Unit,
) {
    var pick by remember { mutableStateOf(DateRangePick.from(step.range)) }
    val chooseEnd = stringResource(R.string.backup_csv_choose_end, pick.start.format(RANGE_DATE))
    val spec =
        CalendarSpec(
            title = stringResource(R.string.backup_csv_title),
            today = step.today,
            first = pick.start,
            last = pick.finish ?: pick.start,
            summary = if (pick.finish == null) chooseEnd else null,
            canSave = pick.finish != null,
        )
    DateCalendarDrawer(
        spec = spec,
        actions =
            CalendarActions(
                onTap = { pick = pick.tapped(it) },
                onSave = { pick.toRange()?.let(onConfirm) },
                onClose = onDismiss,
            ),
        footer = { CsvWarning() },
    )
}

@Composable
private fun CsvWarning() {
    Text(
        text = stringResource(R.string.backup_csv_warning),
        style = FintrackScreenText.label(),
        color = FintrackTheme.colors.texts.faint,
        modifier = Modifier.padding(top = FintrackTheme.spacing.medium),
    )
}
