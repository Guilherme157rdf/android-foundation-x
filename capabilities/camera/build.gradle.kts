// Capability OPCIONAL — não incluída em settings.gradle.kts.
// Para ativar: `python3 tools/foundation.py add-capability camera`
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
    implementation(libs.camerax.core)
    implementation(libs.camerax.camera2)
    implementation(libs.camerax.lifecycle)
}
