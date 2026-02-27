package com.example.moviles.Componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

// Permite ver el diseño en el panel de Preview de Android Studio sin ejecutar la app en el celular.
@Preview(showBackground = true)
@Composable
fun Botones() {

    // --- MANEJO DE ESTADO ---

    // 'remember' hace que el valor no se reinicie cada vez que la función se vuelve a dibujar.
    // 'mutableStateOf' crea un estado observable: si cambia, la UI se actualiza sola (Recomposición).

    // Controla si el estado es verdadero o falso (booleano).
    var activo by remember { mutableStateOf(false) }

    // Almacena el texto que se mostrará en pantalla.
    var Textote by remember { mutableStateOf("No texto :(") }

    // --- LÓGICA DE NEGOCIO (Función interna) ---

    fun cambiartexto() {
        // Estructura de control: cambia el String dependiendo del valor actual de 'activo'.
        if (activo) {
            Textote = "Si texto :)"
        } else {
            Textote = "No texto :("
        }
        // Invierte el valor de activo (si era true pasa a false y viceversa).
        activo = !activo
    }

    // --- INTERFAZ DE USUARIO (UI) ---

    // Column: Organiza los elementos uno debajo del otro (verticalmente).
    // fillMaxSize(): Hace que la columna ocupe toda la pantalla.
    Column(modifier = Modifier.fillMaxSize()) {

        // Muestra el valor actual de la variable 'Textote'.
        Text(text = Textote)

        // Componente de Botón.
        Button(
            onClick = {
                // Ejecuta la lógica cuando el usuario presiona el botón.
                cambiartexto()
            },
            // Personalización de colores usando Hexadecimal (0xFF + Color).
            colors = ButtonDefaults.buttonColors(
                contentColor = Color(0xFF1B59B2),    // Color del texto/icono dentro del botón.
                containerColor = Color(0xFF36CB11)   // Color de fondo del botón.
            )
        ) {
            // El texto que aparece "encima" del botón.
            Text("Botón")
        }
    }
}