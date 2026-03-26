package com.example.challenge1

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.challenge1.ui.screens.LoginScreen
import com.example.challenge1.ui.screens.WelcomeScreen
import com.example.challenge1.ui.screens.RegisterScreen

@Composable
fun MainScaffold() {
    // rememberNavController() crea y recuerda el controlador de navegación
    // entre recomposiciones
    val navController = rememberNavController()

    Scaffold { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)  // ← acá va el padding del Scaffold
        ) {
            Image(
                painter = painterResource(R.drawable.background),
                contentDescription = "ImagenDeFondo"
            )

            // NavHost es el contenedor que muestra la pantalla activa.
            // startDestination es la primera pantalla que se ve.
            NavHost(
                navController  = navController,
                startDestination = "welcome"
            ) {
                // Cada composable() registra una ruta con su pantalla
                composable("welcome") {
                    WelcomeScreen(
                        onLoginClick    = { navController.navigate("login") },
                        onRegisterClick = { navController.navigate("register") }
                    )
                }

                composable("login") {
                    LoginScreen(
                        onSignInClick         = { /* lógica futura */ },
                        onForgotPasswordClick = { /* lógica futura */ },
                        onCreateAccountClick  = { navController.navigate("register") }
                    )
                }

                composable("register") {
                    RegisterScreen(
                        onSignUpClick         = { /* lógica futura */ },
                        onAlreadyAccountClick = { navController.navigate("login") }
                    )
                }
            }
        }
    }
}