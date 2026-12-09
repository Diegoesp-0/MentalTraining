package com.example.mentaltraining.model

import com.example.mentaltraining.R

enum class Juego(
    val titulo: String,
    val habilidad: String,
    val descripcion: String,
    val imagen: Int
) {
    SUDOKU(
        "Sudoku", "Lógica",
        "Llena la cuadrícula para que cada fila, columna y bloque tenga los números del 1 al 9 sin repetir.",
        R.drawable.juego_sudoku
    ),
    PAREJAS(
        "Parejas", "Memoria",
        "Voltea dos cartas por turno y encuentra todas las parejas con los menos intentos posibles.",
        R.drawable.juego_parejas
    ),
    SECUENCIA(
        "Secuencia", "Memoria de trabajo",
        "Observa el orden en que se iluminan las casillas y repítelo. Cada ronda suma un paso.",
        R.drawable.juego_secuencia
    ),
    CALCULO(
        "Cálculo", "Cálculo mental",
        "Resuelve cada operación y elige la respuesta correcta.",
        R.drawable.juego_calculo
    ),
    COLORES(
        "Colores", "Atención",
        "Toca el color de la tinta con que está escrita la palabra, no lo que la palabra dice.",
        R.drawable.juego_colores
    ),
    PALABRAS(
        "Palabras", "Lenguaje",
        "Ordena las letras para formar la palabra que corresponde a la pista.",
        R.drawable.juego_palabras
    ),
    EN_ORDEN(
        "En orden", "Velocidad",
        "Toca los números de menor a mayor lo más rápido que puedas.",
        R.drawable.juego_enorden
    )
}

val niveles = listOf("Fácil", "Medio", "Difícil")
