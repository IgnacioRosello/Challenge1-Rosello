package com.example.challenge1.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.challenge1.R
import com.example.challenge1.ui.components.botones.SocialIconButton
import com.example.challenge1.ui.components.textos.LinkText


@Composable
fun SocialLoginSection(
    modifier: Modifier = Modifier
) {
    Column(
        modifier            = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LinkText(text = "Or continue with")

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment     = Alignment.CenterVertically
        ) {
            SocialIconButton(
                icon               = painterResource(id = R.drawable.google),
                contentDescription = "Google",
                onClick            = {}
            )
            SocialIconButton(
                icon               = painterResource(id = R.drawable.facebook),
                contentDescription = "Facebook",
                onClick            = {}
            )
            SocialIconButton(
                icon               = painterResource(id = R.drawable.apple),
                contentDescription = "Apple",
                onClick            = {}
            )
        }
    }
}