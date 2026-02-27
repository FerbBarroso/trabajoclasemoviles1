package com.example.moviles.Ejercicios

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun ExamenTenisSimplificado() {
    // 1. ESTADOS: Variables de puntos (Ahora Snoopy y Bluey)
    var pSnoopy by remember { mutableStateOf("0") }
    var pBluey by remember { mutableStateOf("0") }

    // Variable para saber si ya hay un ganador (Sección II.3)
    val textoGanador = when {
        pSnoopy == "SET" -> "Snoopy gana el partido"
        pBluey == "SET" -> "Bluey es todo un deportista"
        else -> ""
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(8.dp), // Requisito I.8
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- LA CANCHA (Sección I.1 y I.2) ---
        Box(
            modifier = Modifier
                .fillMaxWidth().height(180.dp)
                .background(Color(0xFF388E3C)) // Verde
                .border(2.dp, Color.White) // Líneas blancas
        ) {
            // Línea central vertical
            Divider(Modifier.align(Alignment.Center).fillMaxHeight().width(1.dp), color = Color.White)

            // LA RED (Línea roja horizontal por la mitad)
            Divider(Modifier.align(Alignment.Center), color = Color.Red, thickness = 3.dp)
        }

        Spacer(Modifier.height(16.dp))

        // --- NOMBRES (Sección I.3 y I.4) ---
        Row {
            Text("Snoopy ", fontSize = 18.sp)
            Text("vs", fontSize = 18.sp, fontWeight = FontWeight.Bold) // vs en negritas
            Text(" Bluey", fontSize = 18.sp)
        }

        Spacer(Modifier.height(20.dp))

        // --- MARCADORES Y BOTONES (Sección I.6) ---
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {

            // Jugador 1: Snoopy
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(50.dp).background(Color.Cyan, CircleShape)) // Foto
                Text("Snoopy")
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { pSnoopy = bajarPunto(pSnoopy) }) { // Botón (-)
                        Icon(Icons.Default.Remove, null)
                    }
                    Text(pSnoopy, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    IconButton(onClick = {
                        if (textoGanador == "") { // Bloqueo si hay ganador (II.4)
                            val res = subirPunto(pSnoopy, pBluey)
                            pSnoopy = res.first
                            pBluey = res.second
                        }
                    }) { // Botón (+)
                        Icon(Icons.Default.Add, null)
                    }
                }
            }

            // Jugador 2: Bluey
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(50.dp).background(Color.Yellow, CircleShape)) // Foto
                Text("Bluey")
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { pBluey = bajarPunto(pBluey) }) {
                        Icon(Icons.Default.Remove, null)
                    }
                    Text(pBluey, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    IconButton(onClick = {
                        if (textoGanador == "") {
                            val res = subirPunto(pBluey, pSnoopy)
                            pBluey = res.first
                            pSnoopy = res.second
                        }
                    }) {
                        Icon(Icons.Default.Add, null)
                    }
                }
            }
        }

        // --- RESULTADO FINAL (Sección I.7) ---
        if (textoGanador != "") {
            Spacer(Modifier.height(30.dp))
            Text(textoGanador, color = Color.Blue, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// 4. LÓGICA (Anexo Deuce y Sección II)

fun subirPunto(actual: String, rival: String): Pair<String, String> {
    return when (actual) {
        "0" -> Pair("15", rival)
        "15" -> Pair("30", rival)
        "30" -> Pair("40", rival)
        "40" -> when (rival) {
            "40" -> Pair("Ventaja", "40")
            "Ventaja" -> Pair("40", "40") // Regla Deuce: igualados de nuevo
            else -> Pair("SET", rival)
        }
        "Ventaja" -> Pair("SET", rival) // Gana tras ventaja
        else -> Pair(actual, rival)
    }
}

fun bajarPunto(actual: String): String {
    return when (actual) {
        "SET" -> "40"
        "Ventaja" -> "40"
        "40" -> "30"
        "30" -> "15"
        "15" -> "0"
        else -> "0" // No permite puntaje negativo (II.5)
    }
}