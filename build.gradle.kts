plugins {
    id("fintrack.quality")
    alias(libs.plugins.module.graph.assertion)
}

val emptyAndroidModules =
    listOf(
        ":core:testing",
        ":feature:budget",
        ":feature:credit",
        ":feature:inbox",
        ":feature:investment",
        ":feature:loan",
        ":feature:lock",
        ":feature:statistics",
    )

dependencyAnalysis {
    issues {
        all {
            onAny {
                severity("fail")
            }
        }
        emptyAndroidModules.forEach { modulePath ->
            project(modulePath) {
                onModuleStructure {
                    severity("ignore")
                }
            }
        }
    }
}

moduleGraphAssert {
    restricted =
        arrayOf(
            ":feature:.* -X> :feature:.*",
            ":feature:.* -X> :core:(data|database|datastore)",
        )
}

tasks.named("check") {
    dependsOn("buildHealth", "assertModuleGraph")
}
