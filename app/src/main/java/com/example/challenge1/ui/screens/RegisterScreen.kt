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
import com.example.challenge1.ui.components.textos.ScreenTitle
import com.example.challenge1.ui.components.textos.SubtitleText
import com.example.challenge1.ui.theme.BackgroundGray


@Composable
fun RegisterScreen(
    onSignUpClick: () -> Unit = {},
    onAlreadyAccountClick: () -> Unit = {}
) {
    var email           by remember { mutableStateOf("") }
    var password        by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
            .padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // ── Encabezado ───────────────────────────────────────────────────────
        ScreenTitle(text = "Create Account")

        Spacer(modifier = Modifier.height(10.dp))

        SubtitleText(text = "Create an account so you can explore all the existing jobs")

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

        Spacer(modifier = Modifier.height(16.dp))

        AppTextField(
            value         = confirmPassword,
            onValueChange = { confirmPassword = it },
            placeholder   = "Confirm Password",
            isPassword    = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // ── Botón principal ──────────────────────────────────────────────────
        PrimaryButton(
            text    = "Sign up",
            onClick = onSignUpClick
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ── Ya tengo cuenta ──────────────────────────────────────────────────
        ActionText(
            text = "Already have an account",
            onClick = onAlreadyAccountClick
        )

        Spacer(modifier = Modifier.height(32.dp))

        // ── Social login ─────────────────────────────────────────────────────
        SocialLoginSection()
    }
}
