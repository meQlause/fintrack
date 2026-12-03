package com.meqlause.fintrack.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.meqlause.fintrack.core.designsystem.theme.FintrackTheme

// DOC-08: every empty-state centrepiece side by side, three to a row
@Composable
internal fun EmptyArtGallerySample() {
    Column(verticalArrangement = Arrangement.spacedBy(FintrackTheme.spacing.large)) {
        EmptyArt.entries.chunked(ARTS_PER_ROW).forEach { row ->
            Row { row.forEach { EmptyIllustration(motif = it) } }
        }
    }
}

private const val ARTS_PER_ROW = 2

@Preview(name = "EmptyArt gallery light", showBackground = true)
@Composable
internal fun EmptyArtGalleryLightPreview() {
    ComponentCanvas(darkTheme = false) { EmptyArtGallerySample() }
}

@Preview(name = "EmptyArt gallery dark", showBackground = true)
@Composable
internal fun EmptyArtGalleryDarkPreview() {
    ComponentCanvas(darkTheme = true) { EmptyArtGallerySample() }
}
