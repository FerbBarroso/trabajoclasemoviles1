package com.example.moviles.matematicas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

//@Preview(showBackground =  true)
@Composable
fun NumberTextField (modificador: Modifier, field: (String)-> Unit){
    var number by remember { mutableStateOf(value="") }
    Column(modifier = modificador.background(color = Color.Blue)) {
        Text(text = "Ingresa un número")
        TextField(value = number, onValueChange = { textoEscrito ->
            if (textoEscrito.toIntOrNull() != null){
                number = textoEscrito.toInt().toString()
                field(number)
            }
        })
    }
}

@Preview(showBackground = true)
@Composable
fun NumberTextFieldPreview(){
    var texto by remember {  mutableStateOf(value = "")}
    Column() {
        Text(texto)
        NumberTextField(modificador = Modifier.fillMaxWidth()){
            texto = it
        }
    }
}