package com.example.moviles.Componentes

import android.graphics.drawable.Icon
import android.service.autofill.OnClickAction
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviles.matematicas.NumberTextField

@Preview(showBackground = true)
@Composable
fun CajasTexto(){
    var number by remember {
        mutableStateOf(value = "")
    }
    var number2 by remember {
        mutableStateOf(value = "")
    }
    var result by remember {
        mutableStateOf(value = "")
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            NumberTextField(modificador = Modifier.fillMaxWidth().weight(2f)){ number = it}
            Spacer(modifier = Modifier.fillMaxWidth().weight(weight = 1f))
            NumberTextField(modificador = Modifier.fillMaxWidth().weight(2f)) { number2 = it}
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = {}) {
                Text(text = "Restar")
            }
           /* Text(text = "Borrar todo", modifier = Modifier.clickable(
                OnClick = {
                    result = ""
                    number = ""
                    number2 = ""
                }
            )) */
            IconButton(onClick = {
                if (number.toIntOrNull() != null && number2.toIntOrNull() != null){
                    result = (number.toInt() + number2.toInt()).toString()
                }
                else{
                    result = "Favor de ingresar solo números"
                }
            }) {
                androidx.compose.material3.Icon(imageVector = Icons.Default.Add, contentDescription = "Sumar")
            }
        }
        Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
            Button(onClick = {}) {
                Text(text = "Multiplicar")
            }
            TextButton(onClick = {}) {
                Text(text = "Dividir")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = result)
    }
}