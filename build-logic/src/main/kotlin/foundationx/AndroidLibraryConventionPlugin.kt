/*
 * Copyright (C) 2026 Guilherme157rdf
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

import com.android.build.gradle.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

/** Convenção mínima de biblioteca: SDKs, Java/Kotlin 17. Namespace derivado do path do módulo. */
class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.library")
            extensions.configure(LibraryExtension::class.java) { android ->
                android.compileSdk = 37
                android.defaultConfig.minSdk = 24
                android.defaultConfig.targetSdk = 37
                android.compileOptions.sourceCompatibility = JavaVersion.VERSION_17
                android.compileOptions.targetCompatibility = JavaVersion.VERSION_17
                android.buildFeatures.aidl = false
                android.buildFeatures.buildConfig = false
                android.buildFeatures.shaders = false
                if (android.namespace == null) {
                    val derived = path.removePrefix(":").split("-").joinToString(".")
                    android.namespace = "dev.foundationx.$derived"
                }
            }
            tasks.withType(KotlinCompile::class.java).configureEach {
                compilerOptions.jvmTarget.set(JvmTarget.JVM_17)
            }
        }
    }
}
