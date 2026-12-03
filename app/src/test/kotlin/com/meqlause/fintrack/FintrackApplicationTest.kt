package com.meqlause.fintrack

import assertk.assertThat
import assertk.assertions.contains
import com.meqlause.fintrack.architecture.ProjectPaths
import org.junit.Test
import java.io.File

class FintrackApplicationTest {
    @Test
    fun `given the merged manifest when the app starts then FintrackApplication is the application (NFR-001)`() {
        val manifest =
            File(
                ProjectPaths.root,
                "app/build/intermediates/merged_manifest/release/processReleaseMainManifest/AndroidManifest.xml",
            ).readText()

        assertThat(manifest).contains("android:name=\"${FintrackApplication::class.java.name}\"")
    }
}
