package com.example.moviles.Navegacion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object Report

@Serializable
// Siempre es en el mismo orden que se pone inicialmente aquí en @Serializable
data class ReportModel(val numeroSeccion: Int,
                       val nombreEncargado: String,
                       val nombreSeccion: String)

@Preview(showBackground = true)
@Composable
fun NavManager(innerPadding: PaddingValues = PaddingValues(all = 16.dp)){
    val navController = rememberNavController()
    NavHost(navController, startDestination = Home, modifier = Modifier.padding(innerPadding)){
        composable<Home> {
            HomeView(navController)
        }
        composable<Report> {
            ReportView(navController)
        }
        composable<ReportModel> {
            val datos: ReportModel = it.toRoute()
            // val data: Ruta = it.toRoute
            PDFView(datos)
        }
    }
}

//@Preview(showBackground = true)