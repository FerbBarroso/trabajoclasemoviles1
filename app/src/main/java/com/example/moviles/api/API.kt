package com.example.moviles.api

import android.util.Log

class API {
    private val service =
        RetrofitHelper.getRetrofitService()
    suspend fun getImagenAleatoria(): String{
        val response =
            service.imagenAleatoria() //flecha indica que se está haciendo en corrutina
        val msg: String
        if (response.body()?.status.equals("success")){
            msg = response.body()?.message ?: ""
        }else{
            msg = "Fail"
        }
        Log.d("API_PRUEBA", "status es " + response.body()?.status)
        Log.d("API_PRUEBA ", "message es " + response.body()?.message)
        return msg
    }
    // validación antes de eniar, consumimos, revisamos la información y la regresamos como queremos
}