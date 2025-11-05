package home.ui.home


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import common.ui.bottomNavigation.BottomNavigationBar
import common.ui.scafold.GetScaffoldTopWithBottomBar
import home.ui.home.pages.HomeContent
import home.ui.home.pages.ProfileContent
import home.ui.home.pages.SettingsContent

@ExperimentalMaterial3Api
@Composable
fun homeScreen() {

    var selectedTab by remember { mutableStateOf(0) }

    GetScaffoldTopWithBottomBar(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar (
                title = { Text("Home Screen") },
                navigationIcon = {
                    IconButton(onClick = { /* handle navigation */ }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                }
            )
        },
        bottomBar = {BottomNavigationBar(
            selectedIndex = selectedTab,
            onItemSelected = { index -> selectedTab = index }
        )},
        content = { padding ->
            when (selectedTab) {
                0 -> HomeContent(padding)
                1 -> ProfileContent(padding)
                2 -> SettingsContent(padding)
            }
        }
    )

}