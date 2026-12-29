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

package dev.foundationx.feature.showcase.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import dev.foundationx.core.ui.EmptyState
import dev.foundationx.core.ui.ErrorState
import dev.foundationx.core.ui.FoundationSpacing
import dev.foundationx.core.ui.FoundationXTheme
import dev.foundationx.core.ui.LoadingState
import dev.foundationx.feature.mymodel.navigation.Main

/**
 * Catálogo visual: demonstra componentes oficiais M3 Expressive antes de qualquer
 * componente novo ser criado. O agente deve consultar esta tela primeiro.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowcaseScreen(onOpenExample: (NavKey) -> Unit, modifier: Modifier = Modifier) {
    var showSheet by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf(0) }
    var volume by remember { mutableFloatStateOf(0.5f) }
    var enabled by remember { mutableStateOf(true) }
    var chipOn by remember { mutableStateOf(true) }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Android Foundation X") }) },
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = {}) {
                Icon(Icons.Filled.Add, contentDescription = null)
                Text(" Extended FAB")
            }
        },
        bottomBar = {
            BoxWithConstraints {
                if (maxWidth >= 600.dp) {
                    NavigationRail {
                        NavigationRailItem(selectedTab == 0, { selectedTab = 0 }, icon = {}, label = { Text("Catalog") })
                        NavigationRailItem(selectedTab == 1, { selectedTab = 1 }, icon = {}, label = { Text("Example") })
                    }
                } else {
                    NavigationBar {
                        NavigationBarItem(selectedTab == 0, { selectedTab = 0 }, icon = {}, label = { Text("Catalog") })
                        NavigationBarItem(selectedTab == 1, { selectedTab = 1 }, icon = {}, label = { Text("Example") })
                    }
                }
            }
        },
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).safeDrawingPadding()
                .verticalScroll(rememberScrollState()).padding(FoundationSpacing.md),
            verticalArrangement = Arrangement.spacedBy(FoundationSpacing.md),
        ) {
            Text("Material 3 Expressive catalog", style = MaterialTheme.typography.headlineSmall)
            SearchBar(query = "", onQueryChange = {}, onSearch = {}, active = false, onActiveChange = {},
                leadingIcon = { IconButton(onClick = {}) { Icon(Icons.Filled.Search, "Search") } }) { }
            Row(horizontalArrangement = Arrangement.spacedBy(FoundationSpacing.sm)) {
                Button(onClick = {}) { Text("Button") }
                OutlinedButton(onClick = {}) { Text("Outlined") }
                AssistChip(onClick = {}, label = { Text("Assist") })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(FoundationSpacing.sm)) {
                FilterChip(selected = chipOn, onClick = { chipOn = !chipOn }, label = { Text("Filter") })
                Switch(checked = enabled, onCheckedChange = { enabled = it })
            }
            Text("Volume: ${"%.0f".format(volume * 100)}%")
            Slider(value = volume, onValueChange = { volume = it })
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            TextField(value = "Text field", onValueChange = {})
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(FoundationSpacing.md)) {
                    Text("Card", style = MaterialTheme.typography.titleMedium)
                    Text("Room + Hilt + Flow example já funcional:")
                    Button(onClick = { onOpenExample(Main) }) { Text("Open Room example") }
                }
            }
            ListItem(headlineContent = { Text("List item") }, supportingContent = { Text("Supporting text") })
            Row(horizontalArrangement = Arrangement.spacedBy(FoundationSpacing.sm)) {
                Button(onClick = { showSheet = true }) { Text("Open bottom sheet") }
            }
            LoadingState()
            EmptyState("Empty state", "Nothing here yet.")
            ErrorState("Error state", onRetry = {})
        }
    }
    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        ) {
            Column(Modifier.padding(FoundationSpacing.lg)) { Text("Bottom sheet") }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DefaultPreview() {
    FoundationXTheme { ShowcaseScreen(onOpenExample = {}) }
}
