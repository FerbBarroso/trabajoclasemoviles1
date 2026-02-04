package com.example.moviles.Componentes


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalSee
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviles.R

@Preview (showBackground = true)
@Composable
fun Imagenes(){
    Column(modifier = Modifier.fillMaxSize()) {
        Image(painter = painterResource(R.drawable.snupi),
            modifier = Modifier.size(300.dp).clip(CircleShape),
            contentScale = ContentScale.FillBounds,
            contentDescription = "snoopy con pantalones para tiendas y una camiseta de rayas blanco con rojo")
       Icon(painter = painterResource(R.drawable.baseline_cruelty_free_24),
            contentDescription = "ícono de conejo",
            tint = Color(color = 0xFF673AB7),
            modifier = Modifier.size(100.dp)
        )
        Icon(imageVector = Icons.Filled.LocalSee,
            contentDescription = "ícono de cámara",
            tint = Color(color = 0xFF8C0AA2),
            modifier = Modifier.size(50.dp))
    }
}