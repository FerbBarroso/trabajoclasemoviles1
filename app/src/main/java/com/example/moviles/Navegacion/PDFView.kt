package com.example.moviles.Navegacion

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true)
@Composable

fun PDFView(generarReporte: ReportModel = ReportModel(1, "Rene", nombreSeccion = "IT")){
    Column(modifier = Modifier.fillMaxSize()) {
        Text(text = "Nombre de la sección: ${generarReporte.nombreSeccion}")
        Text(text = "Número de la sección: ${generarReporte.numeroSeccion}")
        Text(text = "Nombre del encargado: ${generarReporte.nombreEncargado}")
    }
}

// @Preview(showBackground = true)
@Composable
fun PDFPreview(){
    val reporte = ReportModel(1, "Rene", nombreSeccion = "IT")
    PDFView(generarReporte = reporte)
}