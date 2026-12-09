package com.example.mentaltraining.data

import org.junit.Assert.assertEquals
import org.junit.Test

class RachaTest {

    @Test
    fun sinPartidasLaRachaEsCero() {
        assertEquals(0, calcularRacha(emptySet(), 100))
    }

    @Test
    fun diasSeguidosHastaHoySuman() {
        assertEquals(3, calcularRacha(setOf(98, 99, 100), 100))
    }

    @Test
    fun siAunNoJuegaHoyCuentaHastaAyer() {
        assertEquals(2, calcularRacha(setOf(98, 99), 100))
    }

    @Test
    fun faltarUnDiaRompeLaRacha() {
        assertEquals(0, calcularRacha(setOf(97, 98), 100))
        assertEquals(1, calcularRacha(setOf(97, 98, 100), 100))
    }

    @Test
    fun mejorRachaEsElTramoMasLargo() {
        assertEquals(3, calcularMejorRacha(setOf(1, 2, 3, 7, 8)))
        assertEquals(0, calcularMejorRacha(emptySet()))
    }
}
