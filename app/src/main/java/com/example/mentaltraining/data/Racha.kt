package com.example.mentaltraining.data

import java.time.LocalDate

fun hoy(): Long = LocalDate.now().toEpochDay()

fun calcularRacha(diasJugados: Set<Long>, hoy: Long): Int {
    var dia = if (hoy in diasJugados) hoy else hoy - 1
    var racha = 0
    while (dia in diasJugados) {
        racha++
        dia--
    }
    return racha
}

fun calcularMejorRacha(diasJugados: Set<Long>): Int {
    var mejor = 0
    var actual = 0
    var anterior = Long.MIN_VALUE
    for (dia in diasJugados.sorted()) {
        actual = if (dia == anterior + 1) actual + 1 else 1
        mejor = maxOf(mejor, actual)
        anterior = dia
    }
    return mejor
}
