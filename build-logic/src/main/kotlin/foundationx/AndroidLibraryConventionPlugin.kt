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

package foundationx

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByName
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

/** Convenção mínima de biblioteca: SDKs, Java/Kotlin 17. Namespace derivado do path do módulo. */
class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.library")
            val android = extensions.getByName<LibraryExtension>("android")
            with(android) {
                compileSdk = 37
                defaultConfig.minSdk = 24
                defaultConfig.targetSdk = 37
                compileOptions.sourceCompatibility = JavaVersion.VERSION_17
                compileOptions.targetCompatibility = JavaVersion.VERSION_17
                buildFeatures.aidl = false
                buildFeatures.buildConfig = false
                buildFeatures.shaders = false
                if (namespace == null) {
                    val derived = path.removePrefix(":").split("-").joinToString(".")
                    namespace = "dev.foundationx.$derived"
                }
            }
            tasks.withType(KotlinCompile::class.java).configureEach {
                compilerOptions.jvmTarget.set(JvmTarget.JVM_17)
            }
        }
    }
}
