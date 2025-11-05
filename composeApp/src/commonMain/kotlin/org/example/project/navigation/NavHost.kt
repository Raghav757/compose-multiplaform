package org.example.project.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import home.ui.home.homeScreen
import login.ui.login.LoginScreen
import org.example.project.ui.splashscreen.SplashScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController,
        startDestination = "splash") {
        composable("splash") {
            SplashScreen(onNavigateNext = {
                navController.navigate("login") {
                    popUpTo("splash") {
                        inclusive = true
                    }
                }
            })
        }


        composable("login") {
            LoginScreen(onNavigateNext = {
                navController.navigate("home")
            },
               /* onLoginClick = { email, password ->
                    navController.navigate("home") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                },*/
                onSignUpClick = {
//                    // TODO: Navigate to SignUp screen
                },
                onForgotPasswordClick = {
//                    // TODO: Navigate to ForgotPassword screen
                }
            )

        }

        composable("home"){
            homeScreen()
        }
    }
}