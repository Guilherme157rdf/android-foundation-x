/*
 * Copyright (C) 2026 Guilherme157rdf
 * Base: Android Open Source Project (Apache-2.0) — ver LICENSE e NOTICE.md.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// Espelhar versões de gradle/libs.versions.toml (catálogo do projeto).
plugins { `kotlin-dsl` }

dependencies {
    implementation("com.android.tools.build:gradle:9.4.1")
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.20")
    implementation("org.jetbrains.kotlin:compose-compiler-gradle-plugin:2.4.20")
}

gradlePlugin {
    plugins {
        create("foundationxAndroidLibrary") {
            id = "foundationx.android.library"
            implementationClass = "foundationx.AndroidLibraryConventionPlugin"
        }
        create("foundationxAndroidApplication") {
            id = "foundationx.android.application"
            implementationClass = "foundationx.AndroidApplicationConventionPlugin"
        }
        create("foundationxCompose") {
            id = "foundationx.compose"
            implementationClass = "foundationx.ComposeConventionPlugin"
        }
    }
}
