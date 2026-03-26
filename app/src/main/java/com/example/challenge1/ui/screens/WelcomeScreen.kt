package com.example.challenge1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.challenge1.ui.components.botones.PrimaryButton
import com.example.challenge1.ui.components.botones.SecondaryButton
import com.example.challenge1.ui.components.textos.CaptionText
import com.example.challenge1.ui.components.textos.HeroTitle
import com.example.challenge1.ui.imagenes.ImagenWelcome

@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit = {},
    onRegisterClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ImagenWelcome()
        
        Spacer(modifier = Modifier.height(40.dp))
        
        HeroTitle(text = "Discover Your\nDream Job Here")
        
        Spacer(modifier = Modifier.height(12.dp))
        
        CaptionText(
            text = "Explore all the existing job roles based on your\ninterest and study major"
        )
        
        Spacer(modifier = Modifier.height(40.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            PrimaryButton(
                text = "Login",
                onClick = onLoginClick,
                modifier = Modifier.weight(1f)
            )
            SecondaryButton(
                text = "Register",
                onClick = onRegisterClick,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
