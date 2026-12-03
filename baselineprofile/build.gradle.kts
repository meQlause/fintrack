plugins {
    id("fintrack.android.baselineprofile")
    alias(libs.plugins.baselineprofile)
}

dependencies {
    implementation(libs.androidx.test.ext.junit)
    implementation(libs.androidx.test.uiautomator)
    implementation(libs.baselineprofile.benchmark)
    implementation(libs.benchmark.macro)
    implementation(libs.junit4)
}

baselineProfile {
    useConnectedDevices = true
}
