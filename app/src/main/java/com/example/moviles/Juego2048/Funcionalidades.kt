package com.example.moviles.Juego2048

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Cached
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun VistaPreviaJuego() {
    PantallaPrincipalDelJuego()
}

@Composable
fun PantallaPrincipalDelJuego() {
    var pantallaActual by remember { mutableStateOf(0) } // 0: Juego, 1: PantallaScore, 2: GameOver
    var nombreDelJugador by remember { mutableStateOf("Escribe tu nombre") }

    var espacio1 by remember { mutableStateOf(0) }; var espacio2 by remember { mutableStateOf(0) }
    var espacio3 by remember { mutableStateOf(0) }; var espacio4 by remember { mutableStateOf(0) }
    var espacio5 by remember { mutableStateOf(0) }; var espacio6 by remember { mutableStateOf(0) }
    var espacio7 by remember { mutableStateOf(0) }; var espacio8 by remember { mutableStateOf(0) }
    var espacio9 by remember { mutableStateOf(0) }; var espacio10 by remember { mutableStateOf(0) }
    var espacio11 by remember { mutableStateOf(0) }; var espacio12 by remember { mutableStateOf(0) }
    var espacio13 by remember { mutableStateOf(0) }; var espacio14 by remember { mutableStateOf(0) }
    var espacio15 by remember { mutableStateOf(0) }; var espacio16 by remember { mutableStateOf(0) }

    val numeroMasAlto = maxOf(espacio1, espacio2, espacio3, espacio4, espacio5, espacio6, espacio7, espacio8,
        espacio9, espacio10, espacio11, espacio12, espacio13, espacio14, espacio15, espacio16)

    val seTerminoElJuego = numeroMasAlto > 2048

    if (pantallaActual == 1) {
        PantallaScore()
    } else if (pantallaActual == 2 || seTerminoElJuego) {
        GameOver(
            nombreDelJugador = nombreDelJugador,
            onPlayAgain = {
                espacio1 = 0; espacio2 = 0; espacio3 = 0; espacio4 = 0
                espacio5 = 0; espacio6 = 0; espacio7 = 0; espacio8 = 0
                espacio9 = 0; espacio10 = 0; espacio11 = 0; espacio12 = 0
                espacio13 = 0; espacio14 = 0; espacio15 = 0; espacio16 = 0
                pantallaActual = 0
            }
        )
    } else {
        Column(
            modifier = Modifier.fillMaxSize().background(Color(0xFFFAF8EF)).padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Menu, null, tint = Color(0xFF756452), modifier = Modifier.size(35.dp))
                Text("2048", fontSize = 45.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF756452), fontFamily = FontFamily.SansSerif)
                Icon(Icons.Default.Refresh, null, tint = Color(0xFF756452), modifier = Modifier.size(35.dp).clickable {
                    espacio1 = 0; espacio2 = 0; espacio3 = 0; espacio4 = 0; espacio5 = 0; espacio6 = 0; espacio7 = 0; espacio8 = 0; espacio9 = 0; espacio10 = 0; espacio11 = 0; espacio12 = 0; espacio13 = 0; espacio14 = 0; espacio15 = 0; espacio16 = 0
                })
            }

            val puntajeTotal = espacio1 + espacio2 + espacio3 + espacio4 + espacio5 + espacio6 + espacio7 + espacio8 +
                    espacio9 + espacio10 + espacio11 + espacio12 + espacio13 + espacio14 + espacio15 + espacio16

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(15.dp)) {
                Box(modifier = Modifier.height(50.dp).background(Color(0xFFEAE7DA), RoundedCornerShape(18.dp)).weight(1f), contentAlignment = Alignment.Center) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(50.dp)) {
                        Text("SCORE", color = Color(0xFFA79A89), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text(puntajeTotal.toString(), color = Color(0xFFA79A89), fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
                Box(modifier = Modifier.height(50.dp).background(Color(0xFFFAF8EF), RoundedCornerShape(18.dp)).border(2.5.dp, Color(0xFFEAE7DA), RoundedCornerShape(20.dp)).weight(1f), contentAlignment = Alignment.Center) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(50.dp)) {
                        Text("BEST", color = Color(0xFFA79A89), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text(numeroMasAlto.toString(), color = Color(0xFFA79A89), fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }

            Box(modifier = Modifier.fillMaxWidth().aspectRatio(1f).background(Color(0xFF9C8777), RoundedCornerShape(12.dp)).padding(7.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Row(Modifier.weight(1f), Arrangement.spacedBy(8.dp)) {
                        CuadroDelTablero(espacio1) { espacio1 = proximoValor(espacio1) }
                        CuadroDelTablero(espacio2) { espacio2 = proximoValor(espacio2) }
                        CuadroDelTablero(espacio3) { espacio3 = proximoValor(espacio3) }
                        CuadroDelTablero(espacio4) { espacio4 = proximoValor(espacio4) }
                    }
                    Row(Modifier.weight(1f), Arrangement.spacedBy(8.dp)) {
                        CuadroDelTablero(espacio5) { espacio5 = proximoValor(espacio5) }
                        CuadroDelTablero(espacio6) { espacio6 = proximoValor(espacio6) }
                        CuadroDelTablero(espacio7) { espacio7 = proximoValor(espacio7) }
                        CuadroDelTablero(espacio8) { espacio8 = proximoValor(espacio8) }
                    }
                    Row(Modifier.weight(1f), Arrangement.spacedBy(8.dp)) {
                        CuadroDelTablero(espacio9) { espacio9 = proximoValor(espacio9) }
                        CuadroDelTablero(espacio10) { espacio10 = proximoValor(espacio10) }
                        CuadroDelTablero(espacio11) { espacio11 = proximoValor(espacio11) }
                        CuadroDelTablero(espacio12) { espacio12 = proximoValor(espacio12) }
                    }
                    Row(Modifier.weight(1f), Arrangement.spacedBy(8.dp)) {
                        CuadroDelTablero(espacio13) { espacio13 = proximoValor(espacio13) }
                        CuadroDelTablero(espacio14) { espacio14 = proximoValor(espacio14) }
                        CuadroDelTablero(espacio15) { espacio15 = proximoValor(espacio15) }
                        CuadroDelTablero(espacio16) { espacio16 = proximoValor(espacio16) }
                    }
                }
            }
            Box(
                modifier = Modifier
                    .background(color = Color(0xFFE7E2D4), shape = RoundedCornerShape(20.dp))
                    .padding(20.dp)
                    .align(Alignment.CenterHorizontally)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .background(Color(0xFFBAAC9A), shape = RoundedCornerShape(12.dp))
                                .clickable { pantallaActual = 1 },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Outlined.ArrowBack, null, tint = Color.White, modifier = Modifier.size(30.dp))
                        }
                        Spacer(modifier = Modifier.height(5.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Box(modifier = Modifier.width(15.dp).height(3.dp).background(Color(0xFF9E9286)))
                            Box(modifier = Modifier.width(15.dp).height(3.dp).background(Color(0xFF9E9286)))
                        }
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .background(Color(0xFFBAAC9A), shape = RoundedCornerShape(12.dp))
                                .clickable { pantallaActual = 2 },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Outlined.Cached, null, tint = Color.White, modifier = Modifier.size(30.dp))
                        }
                        Spacer(modifier = Modifier.height(5.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Box(modifier = Modifier.width(15.dp).height(3.dp).background(Color(0xFF9E9286)))
                            Box(modifier = Modifier.width(15.dp).height(3.dp).background(Color(0xFFD4CDBE)))
                        }
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .background(Color(0xFFDCD5C6), shape = RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Apps, null, tint = Color.White, modifier = Modifier.size(30.dp))
                        }
                        Spacer(modifier = Modifier.height(5.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Box(modifier = Modifier.width(15.dp).height(3.dp).background(Color(0xFFD4CDBE)))
                            Box(modifier = Modifier.width(15.dp).height(3.dp).background(Color(0xFFD4CDBE)))
                        }
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                Text("Tu nombre: ", color = Color.Gray, fontSize = 14.sp)
                BasicTextField(
                    value = nombreDelJugador,
                    onValueChange = { nombreDelJugador = it },
                    textStyle = TextStyle(color = Color(0xFF756452), fontWeight = FontWeight.Bold, fontSize = 16.sp),
                    modifier = Modifier.border(1.dp, Color.LightGray).padding(5.dp).width(150.dp)
                )
            }
        }
    }
}
fun proximoValor(actual: Int): Int = if (actual == 0) 2 else actual * 2

fun colorDeFondo(valor: Int): Color {
    return when(valor) {
        0 -> Color(0xFFC2A59D)
        2 -> Color(0xFFEEE4DA)
        4 -> Color(0xFFEBD9B6)
        8 -> Color(0xFFF1AE73)
        16 -> Color(0xFFF58E62)
        32 -> Color(0xFFF27B5D)
        64 -> Color(0xFFF1603D)
        128 -> Color(0xFFF3CF57)
        256 -> Color(0xFFEDCC61)
        512 -> Color(0xFFB29533)
        1024 -> Color(0xFFEDC53F)
        2048 -> Color(0xFFB65500)
        else -> Color(0xFF3C3A32)
    }
}

@Composable
fun RowScope.CuadroDelTablero(valor: Int, alPresionar: () -> Unit) {
    Box(
        modifier = Modifier.weight(1f).fillMaxHeight()
            .background(colorDeFondo(valor), RoundedCornerShape(10.dp))
            .clickable { alPresionar() },
        contentAlignment = Alignment.Center
    ) {
        if (valor > 0) {
            Text(
                text = valor.toString(),
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (valor <= 4) Color(0xFF756452) else Color.White
            )
        }
    }
}