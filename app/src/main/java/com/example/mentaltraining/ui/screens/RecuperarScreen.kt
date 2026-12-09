package com.example.mentaltraining.ui.screens

import android.widget.Toast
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mentaltraining.ui.components.BotonPrincipal
import com.example.mentaltraining.ui.components.CampoTexto
import com.example.mentaltraining.ui.components.EncabezadoLogo
import com.example.mentaltraining.ui.components.MensajeError
import com.example.mentaltraining.ui.theme.Crema
import com.example.mentaltraining.ui.theme.Fondo
import com.example.mentaltraining.ui.theme.Menta
import com.example.mentaltraining.ui.theme.MentaLogo
import com.example.mentaltraining.viewmodel.MentalViewModel

@Composable
fun RecuperarScreen(viewModel: MentalViewModel, onVolver: () -> Unit) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var pregunta by remember { mutableStateOf("") }
    var respuesta by remember { mutableStateOf("") }
    var nuevaPassword by remember { mutableStateOf("") }
    var confirmar by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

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
        Text("Recuperar contraseña", color = Crema, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        if (pregunta.isEmpty()) {
            Text("Escribe el email de tu cuenta.", color = MentaLogo, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))
            CampoTexto(email, { email = it }, "Email")
        } else {
            Text("Responde tu pregunta de seguridad:", color = MentaLogo, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(pregunta, color = Menta, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            CampoTexto(respuesta, { respuesta = it }, "Respuesta")
            Spacer(modifier = Modifier.height(12.dp))
            CampoTexto(nuevaPassword, { nuevaPassword = it }, "Nueva contraseña", esPassword = true)
            Spacer(modifier = Modifier.height(12.dp))
            CampoTexto(confirmar, { confirmar = it }, "Confirmar contraseña", esPassword = true)
        }

        MensajeError(error)

        Spacer(modifier = Modifier.height(20.dp))
        if (pregunta.isEmpty()) {
            BotonPrincipal("Continuar") {
                if (email.isBlank()) {
                    error = "Escribe tu email."
                } else {
                    viewModel.buscarPregunta(
                        email,
                        onEncontrada = {
                            pregunta = it
                            error = ""
                        },
                        onError = { error = it }
                    )
                }
            }
        } else {
            BotonPrincipal("Cambiar contraseña") {
                when {
                    respuesta.isBlank() -> error = "Escribe tu respuesta."
                    nuevaPassword.length < 4 -> error = "La contraseña debe tener al menos 4 caracteres."
                    nuevaPassword != confirmar -> error = "Las contraseñas no coinciden."
                    else -> viewModel.cambiarPassword(
                        email,
                        respuesta,
                        nuevaPassword,
                        onExito = {
                            Toast.makeText(context, "Contraseña actualizada. Ya puedes iniciar sesión.", Toast.LENGTH_LONG).show()
                            onVolver()
                        },
                        onError = { error = it }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextButton(onClick = onVolver) {
                Text("Volver a iniciar sesión", color = MentaLogo, fontSize = 16.sp, textDecoration = TextDecoration.Underline)
            }
        }
    }
}
