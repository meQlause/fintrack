package com.meqlause.fintrack.feature.credit.instalment

import com.meqlause.fintrack.core.domain.usecase.DeleteInstalmentPlanUseCase
import com.meqlause.fintrack.core.domain.usecase.PayOffInstalmentUseCase
import javax.inject.Inject

internal class InstalmentActions
    @Inject
    constructor(
        val payOffInstalment: PayOffInstalmentUseCase,
        val deleteInstalment: DeleteInstalmentPlanUseCase,
    )
