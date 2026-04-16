package com.example.moviles.api



data class ImagenRandom(
    // Si tuvieran nombres raros en la API se puede poner antes @SerializedName(value ="nombre")
    val message: String,
    val status: String,
)
