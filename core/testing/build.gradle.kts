plugins {
    id("fintrack.android.library")
}

dependencies {
    api(project(":core:model"))
    api(project(":core:domain"))
    api(libs.junit4)
    api(libs.coroutines.core)
    implementation(libs.coroutines.test)
    implementation(libs.assertk)
}
