package com.example.challenge1.ui.components.textos

import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.challenge1.ui.theme.LinkBlue
import com.example.challenge1.ui.theme.PrimaryBlue
import com.example.challenge1.ui.theme.TextDark
import com.example.challenge1.ui.theme.TextGray
import com.example.challenge1.ui.theme.TextMedium

/** Título principal de pantalla en azul (ej: "Login here", "Create Account"). */
@Composable
fun ScreenTitle(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text       = text,
        fontSize   = 26.sp,
        fontWeight = FontWeight.Bold,
        color      = PrimaryBlue,
        textAlign  = TextAlign.Center,
        modifier   = modifier
    )
}

/** Subtítulo descriptivo debajo del título principal. */
@Composable
fun SubtitleText(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text      = text,
        fontSize  = 15.sp,
        color     = TextMedium,
        textAlign = TextAlign.Center,
        modifier  = modifier
    )
}

/** Texto de cuerpo grande y negrita (ej: "Discover Your Dream Job here"). */
@Composable
fun HeroTitle(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text       = text,
        fontSize   = 26.sp,
        fontWeight = FontWeight.Bold,
        color      = TextDark,
        textAlign  = TextAlign.Center,
        lineHeight = 34.sp,
        modifier   = modifier
    )
}

/** Texto pequeño gris (ej: descripciones de bienvenida). */
@Composable
fun CaptionText(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text      = text,
        fontSize  = 13.sp,
        color     = TextGray,
        textAlign = TextAlign.Center,
        modifier  = modifier
    )
}

/** Link de texto clickeable (ej: "Forgot your password?", "Or continue with"). */
@Composable
fun LinkText(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Text(
        text      = text,
        fontSize  = 13.sp,
        color     = LinkBlue,
        modifier  = modifier.clickable(onClick = onClick)
    )
}

/** Texto normal centrado para acciones secundarias (ej: "Create new account"). */
@Composable
fun ActionText(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Text(
        text      = text,
        fontSize  = 14.sp,
        color     = TextMedium,
        textAlign = TextAlign.Center,
        modifier  = modifier.clickable(onClick = onClick)
    )
}
