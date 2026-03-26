package com.example.challenge1.ui.imagenes

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.challenge1.R

@Composable
fun ImagenWelcome () {
    Image(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
            //.height(280.dp),
        painter = painterResource(id = R.drawable.welcome_image),
        contentDescription = "Welcome Image",
    )
}
