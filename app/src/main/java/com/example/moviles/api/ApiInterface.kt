package com.example.moviles.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterface {
    @GET("breeds/image/random")
    suspend fun imagenAleatoria(): Response<ImagenRandom>

        @GET(value = "breed/hound/images")
        suspend fun listaImagenesDePerrosPorRaza(
            @Path(value = "raza") raza: String):
                Response<ImagenesRaza>
}

