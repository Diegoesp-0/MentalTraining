package com.example.mentaltraining.juegos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun SecuenciaScreen(nivel: Int, onTerminar: (puntos: Int, detalle: String) -> Unit) {
    val lado = if (nivel == 0) 2 else 3
    val casillas = lado * lado
    val velocidad = listOf(800L, 600L, 450L)[nivel]
    val secuencia = remember { mutableStateListOf(Random.nextInt(casillas), Random.nextInt(casillas), Random.nextInt(casillas)) }
    var ronda by remember { mutableIntStateOf(1) }
    var posicion by remember { mutableIntStateOf(0) }
    var encendida by remember { mutableIntStateOf(-1) }
    var mostrando by remember { mutableStateOf(true) }
    var mejor by remember { mutableIntStateOf(0) }
    var fallo by remember { mutableStateOf(false) }

    LaunchedEffect(ronda) {
        mostrando = true
        posicion = 0
        delay(700)
        for (paso in secuencia) {
            encendida = paso
            delay(velocidad)
            encendida = -1
            delay(velocidad / 3)
        }
        mostrando = false
    }

    AlTerminar(fallo) {
        val puntos = (mejor * listOf(8, 11, 14)[nivel]).coerceAtLeast(10)
        val detalle = if (mejor == 0) "No completaste ninguna secuencia" else "Secuencia más larga: $mejor pasos"
        onTerminar(puntos, detalle)
    }

    fun tocar(i: Int) {
        if (mostrando || fallo) return
        if (i != secuencia[posicion]) {
            fallo = true
            return
        }
        posicion++
        if (posicion == secuencia.size) {
            mejor = secuencia.size
            secuencia.add(Random.nextInt(casillas))
            ronda++
        }
    }

    val estado = when {
        fallo -> "¡Fallaste!"
        mostrando -> "Observa…"
        else -> "Tu turno ($posicion de ${secuencia.size})"
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Ronda $ronda", style = MaterialTheme.typography.titleMedium)
        Text(estado, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(24.dp))
        Cuadricula(columnas = lado, filas = lado) { i, modifier ->
            Casilla(
                numero = i + 1,
                encendida = encendida == i,
                modifier = modifier,
                onClick = { tocar(i) }
            )
        }
    }
}

@Composable
private fun Casilla(numero: Int, encendida: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val colores = MaterialTheme.colorScheme
    Button(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (encendida) colores.primary else colores.secondaryContainer,
            contentColor = if (encendida) colores.onPrimary else colores.onSecondaryContainer
        ),
        modifier = modifier.padding(6.dp)
    ) {
        Text("$numero", style = MaterialTheme.typography.headlineMedium)
    }
}
