package com.example.theloffle.core.imageReducer

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.ByteArrayOutputStream

actual fun imageReducer(bytes: ByteArray, max: Int, quality: Int): ByteArray {
    // Se convierten los bytes en una imagen en memoria usando un bitmap
    val original = BitmapFactory.decodeByteArray(bytes, 0, bytes.size) ?: return bytes

    // Cuanto hay que encoger lo hacemos en base al lado mas largo para que la imagen no se deforme
    val scale = max.toFloat() / maxOf(original.width, original.height)

    // Si ya es lo suficientemente pequeña no se hace nada
    if (scale >= 1f) return bytes

    // Nuevo tamanio manteniendo la proporcion
    val newWidth = (original.width * scale).toInt()
    val newHeight = (original.height * scale).toInt()

    // Creamos usando el bitmap la nueva imagen reducida
    val reduced = Bitmap.createScaledBitmap(original, newWidth, newHeight, true)

    // Se guarda comprimida como JPEG
    val output = ByteArrayOutputStream()
    reduced.compress(Bitmap.CompressFormat.JPEG, quality, output)
    return output.toByteArray()
}
/*
* Se supone que segun la documentacion de FileKit(https://filekit.mintlify.app/core/image-and-video-utils)
* habia una funcion compressImage
* que sirve para que la imagen quede comprimida ya que el tamaño maximo
* que se puede leer en android por fila es de 2mb y la mayoria de fotos
* ocupan mas. Por algun motivo no me deja usar la funcion, he probado con varias versiones y nada.
* Como no funciona la unica opcion que he encontrado que no me parece ridicula ni rara es el
* uso de un bitmap que me ha proporcionado la ia. Hablando con ella he comprendido como funciona
* pero el codigo base me lo ha dado una ia.
* El funcionamiento es el pasar la imagen original a un bitmap, luego a ese bitmap, si es muy grande,
* le reducimos la escala y lo convertimos en un bitmap mas pequeño y de tamaño correcto
* y ya ese bitmap lo pasamos a formato JPEG pero de tamaño valido.
* */