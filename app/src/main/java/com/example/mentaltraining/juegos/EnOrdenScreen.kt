package com.example.mentaltraining.juegos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

private fun calcularPuntos(nivel: Int, total: Int, milisegundos: Long, fallos: Int): Int {
    val maximo = listOf(60, 100, 140)[nivel]
    val objetivo = listOf(1.2f, 1.0f, 0.9f)[nivel] * total
    val segundos = (milisegundos / 1000f).coerceAtLeast(0.1f)
    val base = (maximo * objetivo / segundos).toInt().coerceIn(10, maximo)
    return (base - 2 * fallos).coerceAtLeast(10)
}

@Composable
fun EnOrdenScreen(nivel: Int, onTerminar: (puntos: Int, detalle: String) -> Unit) {
    val lado = 3 + nivel
    val total = lado * lado
    val numeros = remember { (1..total).shuffled() }
    var siguiente by remember { mutableIntStateOf(1) }
    var fallos by remember { mutableIntStateOf(0) }
    var inicio by remember { mutableLongStateOf(0L) }
    var transcurrido by remember { mutableLongStateOf(0L) }
    val terminado = siguiente > total
    val tiempo = "%.1f".format(transcurrido / 1000f)

    LaunchedEffect(inicio, terminado) {
        while (inicio > 0 && !terminado) {
            transcurrido = System.currentTimeMillis() - inicio
            delay(100)
        }
    }

    AlTerminar(terminado) {
        onTerminar(calcularPuntos(nivel, total, transcurrido, fallos), "$total números en $tiempo s con $fallos fallos")
    }

    fun tocar(n: Int) {
        val ahora = System.currentTimeMillis()
        if (inicio == 0L) inicio = ahora
        if (n == siguiente) {
            if (n == total) transcurrido = ahora - inicio
            siguiente++
        } else {
            fallos++
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            if (terminado) "¡Listo!" else "Busca el $siguiente",
            style = MaterialTheme.typography.headlineSmall
        )
        Text("Tiempo: $tiempo s")
        Text("Fallos: $fallos")
        Spacer(Modifier.height(16.dp))
        Cuadricula(columnas = lado, filas = lado) { i, modifier ->
            val n = numeros[i]
            Button(
                onClick = { tocar(n) },
                enabled = n >= siguiente,
                shape = MaterialTheme.shapes.medium,
                contentPadding = PaddingValues(0.dp),
                modifier = modifier.padding(4.dp)
            ) {
                Text("$n", style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}
