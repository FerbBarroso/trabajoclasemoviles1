package com.example.moviles.Juego2048

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GameOver(
    nombreDelJugador: String,
    onPlayAgain: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize().background(color = Color(0xFFFAF8EF)).padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Game Over",
                fontSize = 40.sp,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF756452)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Top
        ) {
            Text(text = "7000 points scored in 476 moves. ", fontSize = 14.sp, color = Color(0xFF756452))
            Text(text = "2 powerups used:", fontSize = 14.sp, color = Color(0xFF756452), fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(5.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color(0xFFBBADA0), shape = RoundedCornerShape(8.dp))
                    .clickable { onPlayAgain() }, // Regresa a pantalla funcionalidades
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null, tint = Color.White, modifier = Modifier.size(30.dp))
                Box(modifier = Modifier.size(20.dp).align(Alignment.BottomEnd).offset(x = 6.dp, y = 6.dp).background(Color.White, CircleShape), contentAlignment = Alignment.Center) {
                    Text(text = "3", color = Color(0xFF776E65), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.width(20.dp))
            Box(modifier = Modifier.size(50.dp).background(Color(0xFFBBADA0), shape = RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {
                Icon(imageVector = Icons.Default.Sync, contentDescription = null, tint = Color.White, modifier = Modifier.size(30.dp))
                Box(modifier = Modifier.size(20.dp).align(Alignment.BottomEnd).offset(x = 6.dp, y = 6.dp).background(Color.White, CircleShape), contentAlignment = Alignment.Center) {
                    Text(text = "2", color = Color(0xFF776E65), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Box(modifier = Modifier.fillMaxWidth().padding(10.dp).background(color = Color(0xFF9C8777), shape = RoundedCornerShape(12.dp)).aspectRatio(1f)) {
            Column(modifier = Modifier.fillMaxSize().padding(7.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("2", Color(0xffeee4da), Color(0xFF756452)); CajaInterna("32", Color(0xFFF27B5D))
                    CajaInterna("2", Color(0xffeee4da), Color(0xFF756452)); CajaInterna("4", Color(0xFFEBD9B6), Color(0xFF756452))
                }
                Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("4", Color(0xFFEBD9B6), Color(0xFF756452)); CajaInterna("64", Color(0xFFF1603D))
                    CajaInterna("4", Color(0xFFEBD9B6), Color(0xFF756452)); CajaInterna("128", Color(0xFFF3CF57))
                }
                Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("8", Color(0xfff1ae73)); CajaInterna("256", Color(0xFFF3CF57))
                    CajaInterna("512", Color(0xFFF3CF57)); CajaInterna("8", Color(0xfff1ae73))
                }
                Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("4", Color(0xFFEBD9B6), Color(0xFF756452)); CajaInterna("8", Color(0xfff1ae73))
                    CajaInterna("2", Color(0xffeee4da), Color(0xFF756452)); CajaInterna("4", Color(0xFFEBD9B6), Color(0xFF756452))
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(15.dp)) {
            Box(
                modifier = Modifier.height(50.dp).background(color = Color(0xFF9C8777), shape = RoundedCornerShape(12.dp)).weight(1f)
                    .clickable { onPlayAgain() }, // Acción Play Again
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Play Again", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
            Box(modifier = Modifier.height(50.dp).background(color = Color(0xFFFAF8EF), shape = RoundedCornerShape(18.dp)).border(2.5.dp, Color(0xFFEAE7DA), RoundedCornerShape(12.dp)).weight(1f), contentAlignment = Alignment.Center) {
                Text(text = "Undo", color = Color(0xFFA79A89), fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Textos requeridos
        Text(text = "You're out of undos!", color = Color(0xFFA79A89), fontSize = 16.sp, textAlign = TextAlign.Center)

        // LEYENDA NOMBRE (Debajo de undos)
        Text(
            text = "$nombreDelJugador sigue participando",
            color = Color(0xFF756452),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun RowScope.CajaInterna(numeroVisible: String, colorFondo: Color, colorTexto: Color = Color.White){
    Box(modifier = Modifier.fillMaxHeight().weight(1f).background(colorFondo, shape = RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
        if(numeroVisible.isNotEmpty()){
            Text(text = numeroVisible, color = colorTexto, fontSize = 35.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameOverPreview() {
    GameOver(nombreDelJugador = "Ejemplo", onPlayAgain = {})
}