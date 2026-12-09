package com.example.mentaltraining.juegos

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PalabrasTest {

    private val todas = PalabrasFaciles + PalabrasMedias + PalabrasDificiles

    @Test
    fun soloLetrasMayusculasSinTildes() {
        todas.forEach { (palabra, _) ->
            assertTrue(palabra, palabra.all { it in 'A'..'Z' })
        }
    }

    @Test
    fun cadaNivelTieneElLargoCorrecto() {
        PalabrasFaciles.forEach { assertTrue(it.first, it.first.length in 4..5) }
        PalabrasMedias.forEach { assertTrue(it.first, it.first.length == 6) }
        PalabrasDificiles.forEach { assertTrue(it.first, it.first.length in 7..8) }
    }

    @Test
    fun noHayPalabrasRepetidas() {
        val palabras = todas.map { it.first }
        assertEquals(palabras.size, palabras.toSet().size)
    }
}
