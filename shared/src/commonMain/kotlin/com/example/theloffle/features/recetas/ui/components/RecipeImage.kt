package com.example.theloffle.features.recetas.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlin.io.encoding.Base64

@Composable
// Se encarga de devolver la imagen para dibujarla
// O bien devuelve los bytes decodificados de la imagen o lo que sea que le hayamos pasado
fun rememberImage(imageUrl: String?): Any? {
    return remember(imageUrl) {
        if (imageUrl != null && imageUrl.startsWith("data:image")) {
            Base64.decode(imageUrl.substringAfter("base64,"))
        } else {
            imageUrl
        }
    }
}