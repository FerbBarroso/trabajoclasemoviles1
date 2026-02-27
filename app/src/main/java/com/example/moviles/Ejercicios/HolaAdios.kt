package com.example.moviles.Ejercicios

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
///
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
//
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import android.util.Log

@Preview(showBackground = true)
@Composable
fun MiBoton() {
    // --- ESTADO ---
    // Se usa 'remember' para que la variable no se reinicie al re-dibujar el componente.
    // 'mensaje' guardará el texto que se muestra en pantalla.
    var mensaje by remember { mutableStateOf("Adiós") }

    // Variable booleana para controlar el cambio de estado (true/false)
    var cambio by remember { mutableStateOf(false) }

    // --- DISEÑO (UI) ---
    Column(
        modifier = Modifier.fillMaxSize(), // Ocupa toda la pantalla
        horizontalAlignment = Alignment.CenterHorizontally, // Centra horizontalmente
        verticalArrangement = Arrangement.Center // Centra verticalmente
    ) {
        // Muestra el valor actual de la variable 'mensaje'
        Text(text = mensaje)

        Button(
            onClick = {
                // --- LÓGICA DEL CLIC ---
                // Invierte el valor de 'cambio' (si es true pasa a false y viceversa)
                cambio = !cambio

                if (cambio) {
                    mensaje = "Hola"
                } else {
                    mensaje = "Adiós"
                }

                // Imprime en la consola (Logcat) para depuración
                Log.d("MI_APP", "mensaje nuevo $mensaje")
            },
            modifier = Modifier.fillMaxWidth() // El botón ocupa todo el ancho
            /* colors = ButtonDefaults.buttonColors(
                containerColor = Color.Orange, // Nota: En la primera imagen es naranja, en la segunda es morado
                contentColor = Color.White
            ) */
        ) {
            Text(text = "Aceptar")
        }
    }
}