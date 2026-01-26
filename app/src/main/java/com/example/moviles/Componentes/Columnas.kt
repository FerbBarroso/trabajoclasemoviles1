package com.example.moviles.Componentes

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviles.MyTextView

//@Preview (showBackground = true)
@Composable

fun Columnas(){
    Column(
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier.background(Color.Magenta).padding(end = 30.dp),
        horizontalAlignment = Alignment.End
    ) {
       MyTextView()
        Text(text = "Hello")
        Spacer(Modifier.height(100.dp))
        Text(text = "Hi")
        Spacer(Modifier.height(150.dp))
        Text(text = "Goodbye")
        Spacer(Modifier.height(15.dp))
    }
}

@Preview (showBackground = true)
@Composable

fun Separadores(){
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Bonjour", modifier = Modifier.fillMaxSize().weight(0.25f))
        HorizontalDivider(thickness = 3.dp, color = Color.Blue)
        Text(text = "Au revoir", modifier = Modifier.fillMaxSize().weight(0.5f))
        Text(text = "Hola", modifier = Modifier.fillMaxSize().weight(0.25f))
       //Text(text = "Adios")
        Columnas()
    }
}