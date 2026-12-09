package com.example.mentaltraining.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mentaltraining.ui.components.BotonPrincipal
import com.example.mentaltraining.ui.components.CampoTexto
import com.example.mentaltraining.data.preguntasSeguridad
import com.example.mentaltraining.ui.components.EncabezadoLogo
import com.example.mentaltraining.ui.components.MensajeError
import com.example.mentaltraining.ui.components.SelectorPregunta
import com.example.mentaltraining.ui.theme.Crema
import com.example.mentaltraining.ui.theme.Fondo
import com.example.mentaltraining.ui.theme.MentaLogo
import com.example.mentaltraining.viewmodel.MentalViewModel

@Composable
fun RegistroScreen(
    viewModel: MentalViewModel,
    onCuentaCreada: () -> Unit,
    onVolver: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmar by remember { mutableStateOf("") }
    var pregunta by remember { mutableStateOf(preguntasSeguridad[0]) }
    var respuesta by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    fun validar(): String {
        return when {
            nombre.isBlank() -> "Escribe tu nombre."
            !email.contains("@") || !email.contains(".") -> "Escribe un email válido."
            password.length < 4 -> "La contraseña debe tener al menos 4 caracteres."
            password != confirmar -> "Las contraseñas no coinciden."
            respuesta.isBlank() -> "Escribe la respuesta de seguridad."
            else -> ""
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 28.dp, vertical = 24.dp)
    ) {
        EncabezadoLogo()

        Spacer(modifier = Modifier.height(32.dp))
        Text("Crea tu cuenta", color = Crema, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        CampoTexto(nombre, { nombre = it }, "Nombre")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto(email, { email = it }, "Email")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto(password, { password = it }, "Contraseña", esPassword = true)
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto(confirmar, { confirmar = it }, "Confirmar contraseña", esPassword = true)

        Spacer(modifier = Modifier.height(20.dp))
        Text("Pregunta de seguridad", color = Crema, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("La usarás si olvidas tu contraseña.", color = MentaLogo, fontSize = 15.sp)
        Spacer(modifier = Modifier.height(8.dp))
        SelectorPregunta(pregunta) { pregunta = it }
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto(respuesta, { respuesta = it }, "Respuesta")

        MensajeError(error)

        Spacer(modifier = Modifier.height(20.dp))
        BotonPrincipal("Crear cuenta") {
            error = validar()
            if (error.isEmpty()) {
                viewModel.crearCuenta(nombre, email, password, pregunta, respuesta, onCuentaCreada, onError = { error = it })
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("¿Ya tienes una cuenta?", color = Crema, fontSize = 16.sp)
            TextButton(onClick = onVolver) {
                Text("Inicia sesión", color = MentaLogo, fontSize = 16.sp, textDecoration = TextDecoration.Underline)
            }
        }
    }
}
