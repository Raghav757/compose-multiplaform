package org.example.project.ui


import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import org.example.project.R // <-- change to your app’s actual package name

@Composable
fun resolveIcon(iconKey: String): Painter {
    return painterResource(
        when (iconKey) {
            "home_icon" -> R.drawable.ic_launcher_foreground
            "profile_icon" -> R.drawable.ic_launcher_foreground
            "settings_icon" -> R.drawable.ic_launcher_foreground
            else -> R.drawable.ic_launcher_foreground
        }
    )
}