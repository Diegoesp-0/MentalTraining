package com.example.mentaltraining.data

import java.security.MessageDigest

fun cifrarPassword(password: String): String {
    val bytes = MessageDigest.getInstance("SHA-256").digest(password.toByteArray())
    return bytes.joinToString("") { "%02x".format(it) }
}
