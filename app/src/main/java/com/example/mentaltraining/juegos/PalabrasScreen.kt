package com.example.mentaltraining.juegos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

private const val TOTAL_PALABRAS = 5

private fun desordenar(palabra: String): List<Char> {
    var letras = palabra.toList().shuffled()
    while (letras.joinToString("") == palabra) letras = letras.shuffled()
    return letras
}

@Composable
fun PalabrasScreen(nivel: Int, onTerminar: (puntos: Int, detalle: String) -> Unit) {
    val palabras = remember { palabrasDelNivel(nivel).shuffled().take(TOTAL_PALABRAS) }
    val puntosPorPalabra = listOf(8, 14, 20)[nivel]
    var indice by remember { mutableIntStateOf(0) }
    var aciertos by remember { mutableIntStateOf(0) }
    var puntos by remember { mutableIntStateOf(0) }
    var mensaje by remember { mutableStateOf("") }
    var resuelta by remember { mutableStateOf(false) }
    var pistaUsada by remember { mutableStateOf(false) }
    var terminado by remember { mutableStateOf(false) }
    val usados = remember { mutableStateListOf<Int>() }

    val (palabra, pista) = palabras[indice]
    val letras = remember(indice) { desordenar(palabra) }
    val respuesta = usados.map { letras[it] }.joinToString("")
    val bloqueado = resuelta || terminado

    fun siguiente() {
        if (indice == TOTAL_PALABRAS - 1) {
            terminado = true
        } else {
            indice++
            usados.clear()
            mensaje = ""
            resuelta = false
            pistaUsada = false
        }
    }

    fun tocarLetra(i: Int) {
        usados += i
        mensaje = ""
        if (usados.size < palabra.length) return
        if (usados.map { letras[it] }.joinToString("") == palabra) {
            aciertos++
            puntos += if (pistaUsada) puntosPorPalabra - 4 else puntosPorPalabra
            mensaje = "Correcto"
            resuelta = true
        } else {
            mensaje = "Intenta de nuevo"
            usados.clear()
        }
    }

    fun darPista() {
        usados.clear()
        usados += letras.indexOf(palabra[0])
        pistaUsada = true
        mensaje = ""
    }

    LaunchedEffect(resuelta) {
        if (resuelta) {
            delay(800)
            siguiente()
        }
    }

    AlTerminar(terminado) {
        onTerminar(maxOf(10, puntos), "Adivinaste $aciertos de $TOTAL_PALABRAS palabras")
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Palabra ${indice + 1} de $TOTAL_PALABRAS", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(16.dp))
        Card(Modifier.fillMaxWidth()) {
            Text(
                pista,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            )
        }
        Spacer(Modifier.height(24.dp))
        Text(
            respuesta.padEnd(palabra.length, '_').toList().joinToString(" "),
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(Modifier.height(24.dp))
        val letrasPorFila = if (letras.size > 6) 4 else letras.size
        letras.indices.chunked(letrasPorFila).forEach { fila ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                fila.forEach { i ->
                    Button(
                        onClick = { tocarLetra(i) },
                        enabled = i !in usados && !bloqueado,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                    ) {
                        Text(letras[i].toString(), style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = { usados.removeAt(usados.lastIndex) },
                enabled = usados.isNotEmpty() && !bloqueado,
                modifier = Modifier.weight(1f)
            ) {
                Text("Borrar")
            }
            OutlinedButton(
                onClick = { darPista() },
                enabled = !pistaUsada && !bloqueado,
                modifier = Modifier.weight(1f)
            ) {
                Text("Pista")
            }
            OutlinedButton(
                onClick = { siguiente() },
                enabled = !bloqueado,
                modifier = Modifier.weight(1f)
            ) {
                Text("Saltar")
            }
        }
        if (mensaje.isNotEmpty()) {
            Spacer(Modifier.height(16.dp))
            Text(
                mensaje,
                style = MaterialTheme.typography.titleMedium,
                color = if (resuelta) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
        }
    }
}
