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
import com.example.mentaltraining.ui.components.BotonSecundario
import com.example.mentaltraining.ui.components.CampoTexto
import com.example.mentaltraining.ui.components.EncabezadoLogo
import com.example.mentaltraining.ui.components.MensajeError
import com.example.mentaltraining.ui.theme.Crema
import com.example.mentaltraining.ui.theme.Fondo
import com.example.mentaltraining.ui.theme.MentaLogo
import com.example.mentaltraining.viewmodel.MentalViewModel

@Composable
fun LoginScreen(
    viewModel: MentalViewModel,
    onEntrar: () -> Unit,
    onCrearCuenta: () -> Unit,
    onRecuperar: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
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

        Spacer(modifier = Modifier.height(40.dp))
        Text("Bienvenido", color = Crema, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        CampoTexto(email, { email = it }, "Email")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto(password, { password = it }, "Contraseña", esPassword = true)

        MensajeError(error)

        Spacer(modifier = Modifier.height(20.dp))
        BotonPrincipal("Iniciar sesión") {
            if (email.isBlank() || password.isBlank()) {
                error = "Escribe tu email y tu contraseña."
            } else {
                viewModel.iniciarSesion(email, password, onEntrar, onError = { error = it })
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        BotonSecundario("Entrar como invitado") {
            viewModel.entrarComoInvitado()
            onEntrar()
        }

        Spacer(modifier = Modifier.height(32.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextButton(onClick = onRecuperar) {
                Text("¿Olvidaste tu contraseña?", color = Crema, fontSize = 16.sp)
            }
            Text("¿No tienes una cuenta?", color = Crema, fontSize = 16.sp)
            TextButton(onClick = onCrearCuenta) {
                Text("Crea una", color = MentaLogo, fontSize = 16.sp, textDecoration = TextDecoration.Underline)
            }
        }
    }
}
