package login.ui.login


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import common.ui.SuccessMessage
import login.domain.model.LoginReq
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LoginScreen(
    onNavigateNext: () -> Unit,
   /* onLoginClick: (String, String) -> Unit,*/
    onSignUpClick: () -> Unit,
    onForgotPasswordClick: () -> Unit
) {
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val passwordVisible = remember { mutableStateOf(false) }

    val viewModel = koinViewModel<LoginViewModel>()

    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    val showSuccess = remember { mutableStateOf(false) }


    if (uiState.value.data != null && !showSuccess.value) {
        showSuccess.value = true
        // Delay navigation by 2 seconds
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            onNavigateNext()
        }
    }



    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        when {
            uiState.value.isLoading -> {
                // Loading spinner
                androidx.compose.material3.CircularProgressIndicator()
            }

            showSuccess.value -> {
                // ✅ Success message with seekbar animation
                SuccessMessage(onSuccessComplete = { onNavigateNext() })
            }

            else -> {
                // Normal login UI
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Login", style = MaterialTheme.typography.headlineMedium)

                    OutlinedTextField(
                        value = email.value,
                        onValueChange = { email.value = it },
                        label = { Text("User") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = password.value,
                        onValueChange = { password.value = it },
                        label = { Text("Password") },
                        singleLine = true,
                        visualTransformation = if (passwordVisible.value)
                            VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            val image = if (passwordVisible.value)
                                Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                            IconButton(onClick = {
                                passwordVisible.value = !passwordVisible.value
                            }) {
                                Icon(imageVector = image, contentDescription = null)
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    TextButton(onClick = onForgotPasswordClick) {
                        Text("Forgot Password?")
                    }

                    Button(
                        onClick = {
                            val loginReq = LoginReq(
                                password = password.value,
                                username = email.value
                            )
                            viewModel.login(loginReq)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        enabled = !uiState.value.isLoading
                    ) {
                        Text("Login")
                    }

                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Don't have an account?")
                        TextButton(onClick = onSignUpClick) {
                            Text("Sign Up")
                        }
                    }

                    if (uiState.value.error.isNotEmpty()) {
                        Text(
                            text = uiState.value.error,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

