package com.meqlause.fintrack.feature.category.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.FintrackCard
import com.meqlause.fintrack.core.designsystem.icon.IconCircle
import com.meqlause.fintrack.core.designsystem.icon.IconLook
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.model.Category
import com.meqlause.fintrack.feature.category.CategoryCallbacks
import com.meqlause.fintrack.feature.category.R

@Composable
internal fun CategoryListItem(
    category: Category,
    callbacks: CategoryCallbacks,
    modifier: Modifier = Modifier,
) {
    FintrackCard(modifier = modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(FintrackTheme.spacing.medium),
        ) {
            IconCircle(
                look =
                    IconLook(
                        iconKey = category.profile.appearance.iconKey,
                        colorKey = category.profile.appearance.colorKey,
                    ),
            )
            CategoryTexts(category, callbacks, Modifier.weight(1f))
        }
    }
}

@Composable
private fun CategoryTexts(
    category: Category,
    callbacks: CategoryCallbacks,
    modifier: Modifier = Modifier,
) {
    val archived = category.state.isArchived
    Column(modifier = modifier) {
        Text(
            text = category.profile.name,
            style = FintrackTheme.typography.titleMedium,
            color = FintrackTheme.colors.texts.onSurface,
        )
        if (archived) {
            Text(
                text = stringResource(R.string.category_archived_label),
                style = FintrackTheme.typography.labelMedium,
                color = FintrackTheme.colors.texts.faint,
            )
        }
        ActionRow(category, callbacks, archived)
    }
}

@Composable
private fun ActionRow(
    category: Category,
    callbacks: CategoryCallbacks,
    archived: Boolean,
) {
    Row(horizontalArrangement = Arrangement.spacedBy(FintrackTheme.spacing.medium)) {
        ActionLabel(R.string.category_edit) { callbacks.list.onEdit(category) }
        ActionLabel(R.string.category_move_up) { callbacks.list.onMoveUp(category) }
        ActionLabel(R.string.category_move_down) { callbacks.list.onMoveDown(category) }
        ActionLabel(if (archived) R.string.category_restore else R.string.category_archive) {
            callbacks.list.onSetArchived(category, !archived)
        }
        ActionLabel(R.string.category_delete) { callbacks.list.onDelete(category) }
    }
}

@Composable
private fun ActionLabel(
    textRes: Int,
    onClick: () -> Unit,
) {
    FintrackCard(onClick = onClick) {
        Text(
            text = stringResource(textRes),
            style = FintrackTheme.typography.labelLarge,
            color = FintrackTheme.colors.texts.onSurfaceVariant,
        )
    }
}
