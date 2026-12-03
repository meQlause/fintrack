package com.meqlause.fintrack.feature.inbox

import com.meqlause.fintrack.core.domain.inbox.InboxChoice
import com.meqlause.fintrack.core.domain.usecase.ConfirmInboxItemUseCase
import com.meqlause.fintrack.core.domain.usecase.DismissAllInboxItemsUseCase
import com.meqlause.fintrack.core.domain.usecase.DismissInboxItemUseCase
import com.meqlause.fintrack.core.domain.usecase.RestoreInboxItemUseCase
import com.meqlause.fintrack.core.model.InboxItemId
import javax.inject.Inject

internal class InboxCommands
    @Inject
    constructor(
        private val confirmItem: ConfirmInboxItemUseCase,
        private val dismissItem: DismissInboxItemUseCase,
        private val dismissAllItems: DismissAllInboxItemsUseCase,
        private val restoreItem: RestoreInboxItemUseCase,
    ) {
        suspend fun confirm(choice: InboxChoice) = confirmItem(choice)

        suspend fun dismiss(itemId: InboxItemId) = dismissItem(itemId)

        suspend fun dismissAll() = dismissAllItems()

        suspend fun restore(itemId: InboxItemId) = restoreItem(itemId)
    }
