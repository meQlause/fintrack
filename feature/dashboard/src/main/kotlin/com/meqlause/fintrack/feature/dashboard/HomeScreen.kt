package com.meqlause.fintrack.feature.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.meqlause.fintrack.core.designsystem.theme.FintrackScreenSizes
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme

@Composable
internal fun HomeScreen(
    state: HomeUiState,
    callbacks: HomeCallbacks,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(FintrackTheme.colors.surfaces.background)
                .padding(top = FintrackTheme.spacing.stack),
    ) {
        HomeHeader(
            hasPending = (state as? HomeUiState.Success)?.inbox?.count?.let { it > 0 } ?: false,
            callbacks = callbacks,
            modifier = Modifier.padding(horizontal = FintrackTheme.spacing.gutter),
        )
        when (state) {
            HomeUiState.Loading -> HomeSkeleton(modifier = Modifier.weight(1f))
            is HomeUiState.Success -> HomeBody(state = state, callbacks = callbacks, modifier = Modifier.weight(1f))
        }
    }
    if (state is HomeUiState.Success) {
        HomeDrawers(state = state, callbacks = callbacks)
    }
}

@Composable
private fun HomeBody(
    state: HomeUiState.Success,
    callbacks: HomeCallbacks,
    modifier: Modifier = Modifier,
) {
    val gutter = Modifier.padding(horizontal = FintrackTheme.spacing.gutter)
    Column(modifier = modifier.verticalScroll(rememberScrollState())) {
        HomeHero(state = state, callbacks = callbacks, modifier = Modifier.padding(top = FintrackTheme.spacing.hero))
        if (state.inbox.count > 0) {
            HomeInboxBanner(
                inbox = state.inbox,
                onClick = callbacks.onOpenInbox,
                modifier = gutter.padding(top = FintrackTheme.spacing.stack),
            )
        }
        HomeQuickEntry(
            shortcuts = state.shortcuts,
            callbacks = callbacks,
            modifier = Modifier.padding(top = FintrackTheme.spacing.section),
        )
        HomeCards(state = state, callbacks = callbacks)
        HomeRecentList(
            state = state,
            callbacks = callbacks,
            modifier = gutter.padding(top = FintrackTheme.spacing.block),
        )
        Spacer(modifier = Modifier.height(FintrackScreenSizes.screenBottom))
    }
}

@Composable
private fun HomeCards(
    state: HomeUiState.Success,
    callbacks: HomeCallbacks,
) {
    val gutter = Modifier.padding(horizontal = FintrackTheme.spacing.gutter)
    if (state.bills.bills.isNotEmpty()) {
        HomeBillsCard(
            state = state,
            callbacks = callbacks,
            modifier = gutter.padding(top = FintrackTheme.spacing.stack),
        )
    }
    if (state.categories.isNotEmpty()) {
        HomeCategoryCard(
            state = state,
            onOpen = callbacks.onOpenCategories,
            modifier = gutter.padding(top = FintrackTheme.spacing.stack),
        )
    }
}

@Composable
private fun HomeSkeleton(modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(FintrackTheme.spacing.medium)) {
        HomeSkeletonBlock(modifier = Modifier.weight(HERO_WEIGHT))
        HomeSkeletonBlock(modifier = Modifier.weight(CARD_WEIGHT))
        HomeSkeletonBlock(modifier = Modifier.weight(CARD_WEIGHT))
    }
}

@Composable
private fun HomeDrawers(
    state: HomeUiState.Success,
    callbacks: HomeCallbacks,
) {
    when (state.drawer) {
        HomeDrawer.SUMMARY -> {
            HomeSummaryDrawer(
                state = state,
                onClose = callbacks.onCloseDrawer,
                onOpenWallets = callbacks.onOpenWallets,
            )
        }

        HomeDrawer.CATEGORIES -> {
            HomeCategoriesDrawer(state = state, onClose = callbacks.onCloseDrawer)
        }

        HomeDrawer.SHORTCUTS -> {
            HomeShortcutDrawer(state = state, callbacks = callbacks)
        }

        null -> {
            Unit
        }
    }
}

private const val HERO_WEIGHT = 2f
private const val CARD_WEIGHT = 1f
