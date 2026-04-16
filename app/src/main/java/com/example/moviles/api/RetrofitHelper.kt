package com.example.moviles.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitHelper {
    //Configurar retrofit , creamos el objeto retrofi
    private val URL_BASE = "https://dog.ceo/api/"
// Retrofit pide que la URLBASE tenga diagonal al final
    fun getRetrofitService(): ApiInterface { //Equivalente al nombre de la Interface
        val retrofit =  Retrofit.Builder()
            .baseUrl(URL_BASE)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service: ApiInterface = retrofit.create(ApiInterface::class.java)
        return service
    }
}