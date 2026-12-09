package com.example.mentaltraining.juegos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random

private const val TOTAL_OPERACIONES = 10

private data class Operacion(val texto: String, val respuesta: String, val opciones: List<String>)

private fun sumaOResta(maximo: Int): Pair<String, Int> {
    return if (Random.nextBoolean()) {
        val a = Random.nextInt(1, maximo)
        val b = Random.nextInt(1, maximo - a + 1)
        "$a + $b" to a + b
    } else {
        val a = Random.nextInt(2, maximo + 1)
        val b = Random.nextInt(1, a + 1)
        "$a − $b" to a - b
    }
}

private fun multiplicacion(maximo: Int): Pair<String, Int> {
    val a = Random.nextInt(2, maximo + 1)
    val b = Random.nextInt(2, maximo + 1)
    return "$a × $b" to a * b
}

private fun division(maximo: Int): Pair<String, Int> {
    val divisor = Random.nextInt(2, maximo + 1)
    val cociente = Random.nextInt(2, maximo + 1)
    return "${divisor * cociente} ÷ $divisor" to cociente
}

private fun nuevaOperacion(nivel: Int): Operacion {
    val (texto, respuesta) = when (nivel) {
        0 -> sumaOResta(20)
        1 -> if (Random.nextInt(3) == 0) multiplicacion(10) else sumaOResta(50)
        else -> when (Random.nextInt(4)) {
            0 -> multiplicacion(12)
            1 -> division(12)
            else -> sumaOResta(100)
        }
    }
    val opciones = mutableSetOf(respuesta)
    while (opciones.size < 4) {
        val distractor = respuesta + Random.nextInt(-5, 6)
        if (distractor >= 0) opciones += distractor
    }
    return Operacion(texto, respuesta.toString(), opciones.shuffled().map { it.toString() })
}

@Composable
fun CalculoScreen(nivel: Int, onTerminar: (puntos: Int, detalle: String) -> Unit) {
    val operaciones = remember { List(TOTAL_OPERACIONES) { nuevaOperacion(nivel) } }
    var indice by remember { mutableIntStateOf(0) }
    var aciertos by remember { mutableIntStateOf(0) }
    var elegida by remember { mutableStateOf<String?>(null) }
    val operacion = operaciones[indice]

    LaunchedEffect(elegida) {
        if (elegida != null) {
            delay(900)
            if (indice < TOTAL_OPERACIONES - 1) {
                indice++
                elegida = null
            } else {
                val puntos = maxOf(10, aciertos * listOf(5, 8, 12)[nivel])
                onTerminar(puntos, "Acertaste $aciertos de $TOTAL_OPERACIONES")
            }
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Pregunta ${indice + 1} de $TOTAL_OPERACIONES", style = MaterialTheme.typography.titleMedium)
        Text("Aciertos: $aciertos", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(24.dp))
        Card(Modifier.fillMaxWidth()) {
            Text(
                operacion.texto,
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp)
            )
        }
        Spacer(Modifier.height(24.dp))
        OpcionesDeRespuesta(operacion.opciones, operacion.respuesta, elegida) { opcion ->
            elegida = opcion
            if (opcion == operacion.respuesta) aciertos++
        }
    }
}
