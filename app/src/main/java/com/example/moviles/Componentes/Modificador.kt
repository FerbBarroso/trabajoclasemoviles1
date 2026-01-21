package com.example.moviles.Componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviles.ui.theme.prueba

@Preview(showBackground = true)
@Composable



fun Modificador(){
  Text( text = "Hola",
      modifier = Modifier.fillMaxWidth()
          .background(Color(0xFF6C4DA6))
          .padding(7.dp)
          .background(Color.Black)
          .padding(start = 14.dp)
          .alpha(0.5f) // transparencia del texto
          .blur(0.8.dp) //difuminar
          .border(2.dp, Color.Blue)
          .shadow(20.dp)
          .rotate(180f),
      color = prueba,
      fontSize = 15.sp,
      )
}