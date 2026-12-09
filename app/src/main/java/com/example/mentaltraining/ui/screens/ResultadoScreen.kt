package com.example.mentaltraining.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mentaltraining.model.niveles
import com.example.mentaltraining.ui.components.TarjetaRacha
import com.example.mentaltraining.ui.theme.Ambar
import com.example.mentaltraining.viewmodel.MentalViewModel

@Composable
fun ResultadoScreen(
    viewModel: MentalViewModel,
    onJugarOtraVez: () -> Unit,
    onMenu: () -> Unit
) {
    BackHandler(onBack = onMenu)
    val resultado = viewModel.ultimoResultado ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text("¡Buen trabajo!", style = MaterialTheme.typography.headlineMedium)
        Text(
            "${resultado.juego.titulo} · ${niveles[resultado.nivel]}",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))
        Text(
            "+${resultado.puntos}",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Text("puntos", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(resultado.detalle, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)

        if (resultado.esRecord) {
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Filled.Star, contentDescription = null, tint = Ambar)
                Spacer(modifier = Modifier.width(8.dp))
                Text("¡Nuevo récord!", style = MaterialTheme.typography.titleMedium)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        TarjetaRacha(racha = viewModel.racha, jugoHoy = true)

        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = onJugarOtraVez,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Text("Jugar otra vez")
        }
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedButton(
            onClick = onMenu,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Text("Volver al menú")
        }
    }
}
