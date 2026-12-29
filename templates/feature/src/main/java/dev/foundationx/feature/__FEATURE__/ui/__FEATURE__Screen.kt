package dev.foundationx.feature.__FEATURE__.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.foundationx.core.ui.FoundationXTheme

@Composable
fun __Feature__Screen(modifier: Modifier = Modifier) {
    Text("__Feature__", modifier = modifier)
}

@Preview(showBackground = true)
@Composable
private fun DefaultPreview() {
    FoundationXTheme { __Feature__Screen() }
}
