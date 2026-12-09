package com.example.mentaltraining.juegos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

private const val TOTAL_RONDAS = 12

private data class Tinta(val nombre: String, val color: Color)

private val Tintas = listOf(
    Tinta("Rojo", Color(0xFFD32F2F)),
    Tinta("Azul", Color(0xFF1565C0)),
    Tinta("Verde", Color(0xFF2E7D32)),
    Tinta("Amarillo", Color(0xFFE0A800)),
    Tinta("Morado", Color(0xFF7B1FA2)),
    Tinta("Naranja", Color(0xFFEF6C00))
)

private data class Ronda(val palabra: Tinta, val tinta: Tinta, val opciones: List<String>)

private fun crearRondas(nivel: Int): List<Ronda> {
    val colores = if (nivel == 2) Tintas else Tintas.take(4)
    return List(TOTAL_RONDAS) {
        val tinta = colores.random()
        val palabra = (colores - tinta).random()
        val opciones = if (nivel == 0) colores else colores.shuffled()
        Ronda(palabra, tinta, opciones.map { it.nombre })
    }
}

@Composable
fun ColoresScreen(nivel: Int, onTerminar: (puntos: Int, detalle: String) -> Unit) {
    val rondas = remember { crearRondas(nivel) }
    var indice by remember { mutableIntStateOf(0) }
    var aciertos by remember { mutableIntStateOf(0) }
    var elegida by remember { mutableStateOf<String?>(null) }
    val ronda = rondas[indice]

    LaunchedEffect(elegida) {
        if (elegida != null) {
            delay(700)
            if (indice < TOTAL_RONDAS - 1) {
                indice++
                elegida = null
            } else {
                val puntos = maxOf(10, aciertos * listOf(4, 7, 10)[nivel])
                onTerminar(puntos, "Acertaste $aciertos de $TOTAL_RONDAS")
            }
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Ronda ${indice + 1} de $TOTAL_RONDAS", style = MaterialTheme.typography.titleMedium)
        Text(
            "Toca el color de la tinta, no lo que dice la palabra",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(20.dp))
        Card(
            Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Text(
                ronda.palabra.nombre.uppercase(),
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = ronda.tinta.color,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp)
            )
        }
        Spacer(Modifier.height(20.dp))
        OpcionesDeRespuesta(ronda.opciones, ronda.tinta.nombre, elegida) { opcion ->
            elegida = opcion
            if (opcion == ronda.tinta.nombre) aciertos++
        }
    }
}
