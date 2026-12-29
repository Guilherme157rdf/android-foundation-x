// Capability OPCIONAL — não incluída em settings.gradle.kts.
// Para ativar: `python3 tools/foundation.py add-capability pagination`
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
    implementation(libs.paging.runtime)
    implementation(libs.paging.compose)
}
