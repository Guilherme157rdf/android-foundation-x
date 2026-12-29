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
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByName

/** Compose + BOM 2026.09.00 (espelha gradle/libs.versions.toml). */
class ComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        val android = target.extensions.getByName<LibraryExtension>("android")
        android.buildFeatures.compose = true
        val deps = target.dependencies
        val bom = deps.platform("androidx.compose:compose-bom:2026.09.00")
        deps.add("implementation", bom)
        deps.add("androidTestImplementation", bom)
        deps.add("implementation", "androidx.compose.ui:ui")
        deps.add("implementation", "androidx.compose.ui:ui-tooling-preview")
        deps.add("implementation", "androidx.compose.material3:material3")
        deps.add("debugImplementation", "androidx.compose.ui:ui-tooling")
    }
}
