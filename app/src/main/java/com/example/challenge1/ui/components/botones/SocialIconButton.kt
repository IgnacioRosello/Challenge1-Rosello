package com.example.challenge1.ui.components.botones

import com.example.challenge1.ui.theme.IconBorder
import com.example.challenge1.ui.theme.TextDark

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp


/**
 * Botón cuadrado con ícono para login social (Google, Facebook, Apple).
 *
 * @param icon          Painter del ícono (usá painterResource con el drawable correspondiente).
 * @param contentDescription  Descripción para accesibilidad.
 * @param onClick       Acción al presionar.
 */
@Composable
fun SocialIconButton(
    icon: Painter,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(50.dp)
            .border(1.dp, IconBorder, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(0.dp), // Espacio entre el ícono y el borde
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter            = icon,
            contentDescription = contentDescription,
            tint               = Color.Unspecified,
            modifier           = Modifier.fillMaxSize()
        )
    }
}
