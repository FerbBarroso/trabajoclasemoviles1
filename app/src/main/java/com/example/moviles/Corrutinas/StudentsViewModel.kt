package com.example.moviles.Corrutinas

import android.util.Log
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.lang.Thread.sleep

class StudentsViewModel: ViewModel() {
    var winner by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(true)
        private set

    fun getWinner(){
        isLoading = true
        try{
            viewModelScope.launch {
                winner = ""
                changePerson()
            }
        }catch (e: Exception){
            Log.e("ERROR_BACKGROUND", "Error en el módulo studentsViewModel $e")
        }finally {
            isLoading = false
        }

    }

    suspend fun changePerson(){
        withContext(context = Dispatchers.IO){
            isLoading = true
            delay(5000)
            winner = "Juan Pérez Pérez"
            isLoading = false
        }
    }
}