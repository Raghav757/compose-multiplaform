package common.ui.scafold

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun GetScaffoldTopBar(
    modifier: Modifier,
    title: String,
    topBar: @Composable () -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {

    Scaffold(
        modifier = modifier,
        topBar = {
            topBar()
        }
    ) {
        innerPadding ->
        content(innerPadding)
    }

}