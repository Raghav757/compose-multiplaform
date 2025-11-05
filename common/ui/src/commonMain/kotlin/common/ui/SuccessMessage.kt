package common.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

@Composable
fun SuccessMessage(onSuccessComplete: () -> Unit ) {
    val progress = remember { Animatable(0f) }

    // Animate the progress bar
    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 2000)
        )

        delay(300) // small delay after animation
        onSuccessComplete()
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // ✅ Animated typewriter text
        TypewriterText(
            text = "Welcome to Partner App",
            delayMillis = 60L,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Login Successful 🎉",
            modifier = Modifier.padding(top = 20.dp)
        )

        LinearProgressIndicator(
            progress = { progress.value },
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(0.7f)
                .height(6.dp),
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

@Composable
fun TypewriterText(
    text: String,
    delayMillis: Long = 50L, // delay between letters
    style: TextStyle = MaterialTheme.typography.headlineSmall,
    color: Color = MaterialTheme.colorScheme.primary
) {
    var visibleText by remember { mutableStateOf("") }

    LaunchedEffect(text) {
        visibleText = ""
        text.forEachIndexed { index, _ ->
            visibleText = text.take(index + 1)
            delay(delayMillis)
        }
    }

    Text(
        text = visibleText,
        style = style,
        color = color
    )
}
