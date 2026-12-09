package com.example.mentaltraining.data

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

object ArchivoFoto {

    fun guardarBitmap(context: Context, bitmap: Bitmap): String {
        val archivo = nuevoArchivo(context)
        FileOutputStream(archivo).use { salida ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, salida)
        }
        return archivo.absolutePath
    }

    fun copiarDesdeGaleria(context: Context, uri: Uri): String {
        val archivo = nuevoArchivo(context)
        context.contentResolver.openInputStream(uri)?.use { entrada ->
            FileOutputStream(archivo).use { salida -> entrada.copyTo(salida) }
        }
        return archivo.absolutePath
    }

    fun borrar(ruta: String) {
        if (ruta.isNotEmpty()) File(ruta).delete()
    }

    private fun nuevoArchivo(context: Context): File {
        return File(context.filesDir, "foto_perfil_${System.currentTimeMillis()}.jpg")
    }
}
