package com.meqlause.fintrack.feature.investment.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.meqlause.fintrack.core.designsystem.component.BackAction
import com.meqlause.fintrack.core.designsystem.component.EmptyArt
import com.meqlause.fintrack.core.designsystem.component.EmptyState
import com.meqlause.fintrack.core.designsystem.component.EmptyStateCopy
import com.meqlause.fintrack.core.designsystem.component.HeaderTitle
import com.meqlause.fintrack.core.designsystem.component.ScreenBackHeader
import com.meqlause.fintrack.core.designsystem.component.ScreenGroup
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenSizes
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenText
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme
import com.meqlause.fintrack.core.domain.investment.InvestmentActivity
import com.meqlause.fintrack.core.domain.investment.InvestmentDetail
import com.meqlause.fintrack.core.model.InvestKind
import com.meqlause.fintrack.feature.investment.InvestmentLabels
import com.meqlause.fintrack.feature.investment.R
import com.meqlause.fintrack.feature.investment.component.ActivityRow
import com.meqlause.fintrack.feature.investment.component.ValuationDrawer

@Composable
internal fun InvestmentDetailScreen(
    state: InvestmentDetailUiState,
    callbacks: InvestmentDetailCallbacks,
    modifier: Modifier = Modifier,
) {
    val wallet = state.detail?.account?.wallet
    Column(modifier = modifier.fillMaxSize().background(FintrackTheme.colors.surfaces.background)) {
        ScreenBackHeader(
            title =
                HeaderTitle(
                    text = wallet?.profile?.name.orEmpty(),
                    badge =
                        wallet?.let {
                            stringResource(
                                InvestmentLabels.kindRes(it.kind.investKind ?: InvestKind.OTHER),
                            )
                        },
                ),
            back = BackAction(label = stringResource(R.string.investment_back), onBack = callbacks.onBack),
        )
        DetailContent(state = state, callbacks = callbacks, modifier = Modifier.weight(1f))
    }
    state.valuation?.let { digits ->
        ValuationDrawer(digits = digits, callbacks = callbacks.valuation)
    }
}

@Composable
private fun DetailContent(
    state: InvestmentDetailUiState,
    callbacks: InvestmentDetailCallbacks,
    modifier: Modifier,
) {
    val detail = state.detail
    when {
        !state.loaded -> Unit
        detail == null -> MissingBody(modifier = modifier)
        else -> DetailList(detail = detail, callbacks = callbacks, modifier = modifier)
    }
}

@Composable
private fun MissingBody(modifier: Modifier) {
    EmptyState(
        copy =
            EmptyStateCopy(
                title = stringResource(R.string.investment_missing_title),
                body = stringResource(R.string.investment_missing_body),
            ),
        motif = EmptyArt.CHART,
        modifier = modifier,
    )
}

@Composable
private fun DetailList(
    detail: InvestmentDetail,
    callbacks: InvestmentDetailCallbacks,
    modifier: Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding =
            PaddingValues(
                start = FintrackScreenSizes.screenGutter,
                end = FintrackScreenSizes.screenGutter,
                top = FintrackTheme.spacing.xSmall + FintrackTheme.spacing.xxSmall,
                bottom = FintrackTheme.spacing.xxLarge,
            ),
    ) {
        item { ValueSummary(valuation = detail.account.valuation) }
        item { InvestmentActions(callbacks = callbacks) }
        item { ActivityTimeline(activities = detail.activity) }
    }
}

@Composable
private fun ActivityTimeline(activities: List<InvestmentActivity>) {
    ScreenGroup(label = stringResource(R.string.investment_timeline_title)) {
        activities.forEachIndexed { index, activity ->
            ActivityRow(activity = activity, accountName = null, showDivider = index > 0)
        }
        if (activities.isEmpty()) {
            Text(
                text = stringResource(R.string.investment_activity_none),
                style = FintrackScreenText.style(size = 13f, weight = 400),
                color = FintrackTheme.colors.texts.onSurfaceVariant,
                modifier = Modifier.padding(FintrackScreenSizes.screenGutter),
            )
        }
    }
}
