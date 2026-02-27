package com.example.moviles.Ejercicios

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

// Función de vista previa para ver el diseño en el editor
@Preview(showBackground = true)
@Composable
fun ColumnaFinal() {
    // Contenedor vertical que ocupa todo el tamaño disponible
    Column(modifier = Modifier.fillMaxSize()) {

        // Primer elemento: Ocupa 1/3 del espacio total disponible (Peso 1)
        Text(
            text = "1",
            fontSize = 80.sp,
            modifier = Modifier
                .fillMaxHeight()
                .weight(weight = 1f)
                .background(Color.Blue)
        )

        // Segundo elemento: Ocupa otro 1/3 del espacio (Peso 1)
        Text(
            text = "2",
            fontSize = 80.sp,
            modifier = Modifier
                .fillMaxHeight()
                .weight(weight = 1f)
                .background(Color.Red)
        )

        // Tercer elemento: Ocupa el último 1/3 del espacio (Peso 1)
        Text(
            text = "3",
            fontSize = 80.sp,
            modifier = Modifier
                .fillMaxHeight()
                .weight(weight = 1f)
        )

        /* Explicación del peso:
           Peso total es 3 (1+1+1)
           Cada elemento ocupa 1/3 = 33.33% de la pantalla
        */
    }
}