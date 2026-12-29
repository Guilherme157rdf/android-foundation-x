// Capability OPCIONAL — não incluída em settings.gradle.kts.
// Para ativar: `python3 tools/foundation.py add-capability network`
plugins {
    id("foundationx.android.library")
    id("foundationx.compose")
}

android {
    defaultConfig {
        minSdk = 24
        consumerProguardFiles("consumer-rules.pro")
    }
}

dependencies {
    implementation(project(":core-ui"))
    implementation(libs.retrofit.core)
    implementation(libs.retrofit.kotlinx.serialization)
    implementation(libs.okhttp)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.coroutines.android)
}
