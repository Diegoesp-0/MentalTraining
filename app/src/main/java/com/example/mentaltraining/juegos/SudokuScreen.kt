package com.example.mentaltraining.juegos

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private const val SOLUCION_BASE = "534678912672195348198342567859761423426853791713924856961537284287419635345286179"

internal fun crearSolucion(): List<Int> {
    val numeros = (1..9).shuffled()
    val filas = (0..2).shuffled().flatMap { banda -> (0..2).shuffled().map { banda * 3 + it } }
    val columnas = (0..2).shuffled().flatMap { pila -> (0..2).shuffled().map { pila * 3 + it } }
    return List(81) { i ->
        val digitoBase = SOLUCION_BASE[filas[i / 9] * 9 + columnas[i % 9]]
        numeros[digitoBase - '1']
    }
}

private fun crearTablero(nivel: Int): List<Int> {
    val tablero = crearSolucion().toMutableList()
    val vacias = listOf(35, 45, 55)[nivel]
    (0 until 81).shuffled().take(vacias).forEach { tablero[it] = 0 }
    return tablero
}

private fun choca(tablero: List<Int>, i: Int): Boolean {
    val valor = tablero[i]
    if (valor == 0) return false
    val fila = i / 9
    val columna = i % 9
    for (j in 0 until 81) {
        if (j == i || tablero[j] != valor) continue
        val mismaFila = j / 9 == fila
        val mismaColumna = j % 9 == columna
        val mismoBloque = (j / 9) / 3 == fila / 3 && (j % 9) / 3 == columna / 3
        if (mismaFila || mismaColumna || mismoBloque) return true
    }
    return false
}

@Composable
fun SudokuScreen(nivel: Int, onTerminar: (puntos: Int, detalle: String) -> Unit) {
    val inicial = remember { crearTablero(nivel) }
    val tablero = remember { mutableStateListOf(*inicial.toTypedArray()) }
    var seleccion by remember { mutableIntStateOf(-1) }
    var errores by remember { mutableIntStateOf(0) }
    val terminado = tablero.all { it != 0 } && (0 until 81).none { choca(tablero, it) }

    AlTerminar(terminado) {
        val puntos = (listOf(50, 90, 130)[nivel] - 5 * errores).coerceAtLeast(10)
        onTerminar(puntos, "Resuelto con $errores errores")
    }

    fun poner(valor: Int) {
        if (seleccion < 0 || inicial[seleccion] != 0 || terminado) return
        tablero[seleccion] = valor
        if (choca(tablero, seleccion)) errores++
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Errores: $errores", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Cuadricula(
            columnas = 9,
            filas = 9,
            modifier = Modifier.border(2.dp, MaterialTheme.colorScheme.onSurface)
        ) { i, modifier ->
            Celda(
                valor = tablero[i],
                fija = inicial[i] != 0,
                error = choca(tablero, i),
                seleccionada = i == seleccion,
                bloqueOscuro = (i / 9 / 3 + i % 9 / 3) % 2 == 0,
                modifier = modifier,
                onClick = { seleccion = i }
            )
        }
        Spacer(Modifier.height(16.dp))
        for (numeros in listOf(1..5, 6..9)) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                for (n in numeros) {
                    Button(
                        onClick = { poner(n) },
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(0.dp)
                    ) { Text(n.toString(), style = MaterialTheme.typography.titleMedium) }
                }
                if (numeros.last == 9) {
                    OutlinedButton(
                        onClick = { poner(0) },
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(0.dp)
                    ) { Text("Borrar") }
                }
            }
        }
    }
}

@Composable
private fun Celda(
    valor: Int,
    fija: Boolean,
    error: Boolean,
    seleccionada: Boolean,
    bloqueOscuro: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    val colores = MaterialTheme.colorScheme
    val fondo = when {
        seleccionada -> colores.primaryContainer
        error && !fija -> colores.errorContainer
        bloqueOscuro -> colores.surfaceVariant
        else -> Color.Transparent
    }
    val colorTexto = when {
        fija -> colores.onSurface
        error -> colores.error
        else -> colores.primary
    }
    Box(
        modifier
            .border(0.5.dp, colores.outline)
            .background(fondo)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (valor != 0) {
            Text(
                valor.toString(),
                color = colorTexto,
                fontWeight = if (fija) FontWeight.Bold else FontWeight.Normal,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
