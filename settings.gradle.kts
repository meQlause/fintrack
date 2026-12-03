pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "fintrack"

include(":app")
include(":baselineprofile")
include(
    ":core:model",
    ":core:common",
    ":core:domain",
    ":core:parser",
    ":core:database",
    ":core:datastore",
    ":core:data",
    ":core:notification",
    ":core:security",
    ":core:backup",
    ":core:designsystem",
    ":core:ui",
    ":core:testing",
)
include(
    ":feature:onboarding",
    ":feature:dashboard",
    ":feature:transaction",
    ":feature:inbox",
    ":feature:wallet",
    ":feature:category",
    ":feature:budget",
    ":feature:statistics",
    ":feature:settings",
    ":feature:lock",
    ":feature:credit",
    ":feature:loan",
    ":feature:investment",
)
