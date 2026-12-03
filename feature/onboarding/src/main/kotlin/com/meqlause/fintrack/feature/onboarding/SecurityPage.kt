package com.meqlause.fintrack.feature.onboarding

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

@Composable
internal fun SecurityPage(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        PageIntro(
            title = stringResource(R.string.onboarding_security_title),
            body = stringResource(R.string.onboarding_security_body),
        )
    }
}
