package com.example.mentaltraining.juegos

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SudokuTest {

    private fun esValida(solucion: List<Int>): Boolean {
        for (k in 0 until 9) {
            val fila = (0 until 9).map { solucion[k * 9 + it] }.toSet()
            val columna = (0 until 9).map { solucion[it * 9 + k] }.toSet()
            val bloque = (0 until 9).map {
                solucion[((k / 3) * 3 + it / 3) * 9 + (k % 3) * 3 + it % 3]
            }.toSet()
            if (fila.size != 9 || columna.size != 9 || bloque.size != 9) return false
        }
        return true
    }

    @Test
    fun cadaSolucionGeneradaEsValida() {
        repeat(200) { assertTrue(esValida(crearSolucion())) }
    }

    @Test
    fun lasSolucionesCambianEntrePartidas() {
        val soluciones = List(50) { crearSolucion() }.toSet()
        assertEquals(50, soluciones.size)
    }
}
