package com.example.mentaltraining.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.mentaltraining.data.preguntasSeguridad
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mentaltraining.R
import com.example.mentaltraining.ui.theme.Coral
import com.example.mentaltraining.ui.theme.Crema
import com.example.mentaltraining.ui.theme.Menta
import com.example.mentaltraining.ui.theme.MentaLogo
import com.example.mentaltraining.ui.theme.Placeholder
import com.example.mentaltraining.ui.theme.TextoOscuro

@Composable
fun EncabezadoLogo() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Logo Mental Training",
            modifier = Modifier.size(110.dp)
        )
        Text(
            text = "Mental\nTraining",
            color = Crema,
            fontSize = 32.sp,
            lineHeight = 34.sp,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

@Composable
fun CampoTexto(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    esPassword: Boolean = false
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Placeholder) },
        singleLine = true,
        visualTransformation = if (esPassword) PasswordVisualTransformation() else VisualTransformation.None,
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Crema,
            unfocusedContainerColor = Crema,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor = TextoOscuro,
            unfocusedTextColor = TextoOscuro,
            cursorColor = TextoOscuro
        )
    )
}

@Composable
fun SelectorPregunta(seleccionada: String, onSeleccion: (String) -> Unit) {
    var expandido by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        TextField(
            value = seleccionada,
            onValueChange = {},
            readOnly = true,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = { expandido = true }) {
                    Icon(Icons.Filled.ArrowDropDown, contentDescription = "Elegir pregunta", tint = TextoOscuro)
                }
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Crema,
                unfocusedContainerColor = Crema,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = TextoOscuro,
                unfocusedTextColor = TextoOscuro
            )
        )
        DropdownMenu(
            expanded = expandido,
            onDismissRequest = { expandido = false }
        ) {
            preguntasSeguridad.forEach { pregunta ->
                DropdownMenuItem(
                    text = { Text(pregunta) },
                    onClick = {
                        onSeleccion(pregunta)
                        expandido = false
                    }
                )
            }
        }
    }
}

@Composable
fun BotonPrincipal(texto: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Menta, contentColor = TextoOscuro)
    ) {
        Text(texto, fontSize = 19.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun BotonSecundario(texto: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(2.dp, MentaLogo),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = Crema)
    ) {
        Text(texto, fontSize = 19.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun MensajeError(texto: String) {
    if (texto.isNotEmpty()) {
        Text(texto, color = Coral, modifier = Modifier.padding(top = 8.dp))
    }
}
