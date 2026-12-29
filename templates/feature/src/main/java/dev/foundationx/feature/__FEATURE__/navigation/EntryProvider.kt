package dev.foundationx.feature.__FEATURE__.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import dev.foundationx.feature.__FEATURE__.ui.__Feature__Screen

@Composable
fun EntryProviderScope<NavKey>.__Feature__EntryProvider(backStack: NavBackStack<NavKey>) {
    entry<__FEATURE__Main> {
        __Feature__Screen()
    }
}
