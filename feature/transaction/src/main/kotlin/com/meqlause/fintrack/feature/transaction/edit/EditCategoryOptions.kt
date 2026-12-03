package com.meqlause.fintrack.feature.transaction.edit

import com.meqlause.fintrack.core.designsystem.icon.IconLook
import com.meqlause.fintrack.core.domain.category.CategoryError
import com.meqlause.fintrack.core.model.Category
import com.meqlause.fintrack.core.ui.picker.PickerOption
import com.meqlause.fintrack.feature.transaction.R

internal fun Category.toOption(): PickerOption =
    PickerOption(
        optionKey = categoryId.value.toString(),
        label = profile.name,
        look = IconLook(iconKey = profile.appearance.iconKey, colorKey = profile.appearance.colorKey),
    )

internal fun CategoryError.messageRes(): Int =
    when (this) {
        CategoryError.NAME_REQUIRED -> R.string.transaction_category_error_required
        CategoryError.NAME_TOO_LONG -> R.string.transaction_category_error_long
        CategoryError.NAME_TAKEN -> R.string.transaction_category_error_taken
    }
