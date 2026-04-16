package com.example.moviles.Navegacion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@Composable
fun ReportView(navegante: NavHostController) {
    var nombreSeccion by remember { mutableStateOf(value = "") }
    var numeroSeccion by remember { mutableStateOf(value = "") }
    var nombreEncargado by remember { mutableStateOf(value = "") }
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Reporte de Ventas")
        Button(onClick = {
            navegante.popBackStack()
        }) {
            Text(text = "Regresar")
        }
        TextField(
            value = nombreSeccion,
            onValueChange = { nombreSeccion = it },
            label = { Text("Nombre de la sección") },
        )
        TextField(
            value = numeroSeccion,
            onValueChange = { numeroSeccion = it },
            label = { Text("Número de la sección") },
        )
        TextField(
            value = nombreEncargado,
            onValueChange = { nombreEncargado = it },
            label = { Text("Nombre del encargado") },
        )
        // Siempre es en el mismo orden que se definió en la clase @Serializable
        Button(onClick = {
            navegante.navigate(ReportModel(numeroSeccion = numeroSeccion.trim().toInt(),
                nombreEncargado = nombreEncargado,
                nombreSeccion = nombreSeccion))
        }) {
            Text(text = "Enviar")
        }
    }
}