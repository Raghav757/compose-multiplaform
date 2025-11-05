package org.example.project.ui.splashscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun SplashScreen(onNavigateNext: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(500)
        onNavigateNext()
    }

    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFFFFFFF)),
        contentAlignment = Alignment.Center
    ) {
        Text("My Splash Screen", color = Color.Red, fontSize = 20.sp)
    }
}