package com.example.moviles.Ejercicios

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CropRotate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviles.R

@Preview(showBackground = true)
@Composable
fun ImageView() {
    // Variable de estado para recordar qué imagen se está mostrando.
    // Usamos mutableIntStateOf para guardar la referencia al ID del recurso drawable.
    // Nota: Asegúrate de tener R.drawable.gato definido en tu proyecto.
    var imagenId by remember { mutableIntStateOf(R.drawable.snupi) }

    // Contenedor principal que ocupa toda la pantalla
    Column(modifier = Modifier.fillMaxSize()) {

        // El Box permite encimar elementos (el texto sobre la imagen)
        Box(modifier = Modifier.fillMaxSize()) {

            // --- Imagen de fondo ---
            Image(
                painter = painterResource(id = imagenId),
                contentDescription = "Imagen dinámica",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop // Para que la imagen cubra todo el espacio
            )

            // --- Texto centralizado ---
            Text(
                text = "Un gato",
                modifier = Modifier
                    .alpha(0.6f) // Transparencia ligera
                    .background(Color.Black) // Fondo negro para legibilidad
                    .padding(16.dp)
                    .align(Alignment.Center), // Posiciona el texto en el centro del Box
                color = Color.Yellow,
                fontSize = 65.sp
            )

            // --- Contenedor para el botón en la parte inferior ---
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp) // Espaciado extra inferior
            ) {
                IconButton(
                    onClick = {
                        // Lógica de intercambio: si es gato cambia a delfín, si no, vuelve a gato.
                        imagenId = if (imagenId == R.drawable.snupi) {
                            R.drawable.snoopy
                        } else {
                            R.drawable.snupi
                        }
                    },
                    modifier = Modifier.size(64.dp),
                    // Personalización de colores (según tu código comentado)
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Red,
                        contentColor = Color.White
                    )
                ) {
                    // Icono dentro del botón circular
                    Icon(
                        imageVector = Icons.Rounded.CropRotate,
                        contentDescription = "Icono de cambio imagen",
                        modifier = Modifier.size(42.dp)
                    )
                }
            }
        }
    }
}