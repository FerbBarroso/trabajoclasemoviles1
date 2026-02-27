package com.example.moviles.Ejercicios

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Función que muestra un texto con múltiples decoraciones y scroll
@Preview(showBackground = true)
@Composable
fun TextoCompletoView() {
    Text(
        text = "Saludo tres tristes tigres",
        color = Color.Yellow,
        modifier = Modifier
            .background(Color.Black) // Fondo negro
            .width(width = 85.dp)     // Ancho fijo pequeño para forzar el scroll
            .padding(all = 8.dp)      // Margen interno inicial
            .alpha(alpha = 1.0f)      // Opacidad total
            .blur(radius = 2.dp)      // Efecto de desenfoque
            .border(width = 2.dp, color = Color.Green) // Borde verde
            .padding(top = 16.dp, start = 8.dp)        // Padding extra después del borde
            .horizontalScroll(state = rememberScrollState()) // Habilita el desplazamiento lateral
    )
}