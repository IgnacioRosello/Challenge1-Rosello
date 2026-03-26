package com.example.challenge1.ui.components.textos

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.challenge1.ui.theme.InputBackground
import com.example.challenge1.ui.theme.InputBorder
import com.example.challenge1.ui.theme.PrimaryBlue
import com.example.challenge1.ui.theme.TextGray


/**
 * Campo de texto reutilizable con estilo del diseño.
 *
 * @param value         Valor actual del campo.
 * @param onValueChange Callback cuando cambia el valor.
 * @param placeholder   Texto placeholder (ej: "Email", "Password").
 * @param isPassword    Si es true, oculta el texto con puntos.
 * @param keyboardType  Tipo de teclado (por defecto Text).
 */
@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value         = value,
        onValueChange = onValueChange,
        modifier      = modifier.fillMaxWidth(),
        placeholder   = {
            Text(
                text     = placeholder,
                fontSize = 14.sp,
                color    = TextGray
            )
        },
        visualTransformation = if (isPassword)
            PasswordVisualTransformation()
        else
            VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine      = true,
        shape           = RoundedCornerShape(10.dp),
        colors          = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = InputBackground,
            focusedContainerColor   = InputBackground,
            unfocusedBorderColor    = InputBorder,
            focusedBorderColor      = PrimaryBlue,
        )
    )
}