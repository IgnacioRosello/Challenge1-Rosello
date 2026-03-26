package com.example.challenge1.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.challenge1.ui.components.SocialLoginSection
import com.example.challenge1.ui.components.botones.PrimaryButton
import com.example.challenge1.ui.components.textos.ActionText
import com.example.challenge1.ui.components.textos.AppTextField
import com.example.challenge1.ui.components.textos.LinkText
import com.example.challenge1.ui.components.textos.ScreenTitle
import com.example.challenge1.ui.components.textos.SubtitleText
import com.example.challenge1.ui.theme.BackgroundGray


@Composable
fun LoginScreen(
    onSignInClick: () -> Unit = {},
    onForgotPasswordClick: () -> Unit = {},
    onCreateAccountClick: () -> Unit = {}
) {
    var email    by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
            .padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // ── Encabezado ───────────────────────────────────────────────────────
        ScreenTitle(text = "Login here")

        Spacer(modifier = Modifier.height(10.dp))

        SubtitleText(text = "Welcome back you've\nbeen missed!")

        Spacer(modifier = Modifier.height(32.dp))

        // ── Campos ───────────────────────────────────────────────────────────
        AppTextField(
            value         = email,
            onValueChange = { email = it },
            placeholder   = "Email",
            keyboardType  = KeyboardType.Email
        )

        Spacer(modifier = Modifier.height(16.dp))

        AppTextField(
            value         = password,
            onValueChange = { password = it },
            placeholder   = "Password",
            isPassword    = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        // ── Forgot password ──────────────────────────────────────────────────
        Box(
            modifier      = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterEnd
        ) {
            LinkText(
                text = "Forgot your password?",
                onClick = onForgotPasswordClick
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ── Botón principal ──────────────────────────────────────────────────
        PrimaryButton(
            text    = "Sign in",
            onClick = onSignInClick
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ── Crear cuenta ─────────────────────────────────────────────────────
        ActionText(
            text = "Create new account",
            onClick = onCreateAccountClick
        )

        Spacer(modifier = Modifier.height(32.dp))

        // ── Social login ─────────────────────────────────────────────────────
        SocialLoginSection()
    }
}
