package com.example.moviles.Componentes

import android.R
import android.graphics.Paint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview (showBackground = true)
@Composable

fun Cajas(){
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        CajaInterna(alineacion = Alignment.TopStart, colortext = Color.Black)
        CajaInterna(alineacion = Alignment.BottomEnd, colortext = Color.Blue)
    }
}

// @Preview (showBackground = true)
@Composable
fun CajaInterna(alineacion: Alignment, colortext: Color){
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = alineacion){
        Box(
            modifier = Modifier.size(300.dp)
        ){
            Text(text = "1", Modifier.background(color = Color.Blue).align(Alignment.TopStart), color = colortext, fontSize = 50.sp, fontFamily = FontFamily.Serif)
            Text(text = "2", Modifier.background(color = Color.Magenta).align(Alignment.TopCenter), color = colortext, fontSize = 50.sp, fontFamily = FontFamily.Serif)
            Text(text = "3", Modifier.background(color = Color.Red).align(Alignment.TopEnd), color = colortext, fontSize = 50.sp, fontFamily = FontFamily.Serif)
            Text(text = "4", Modifier.background(color = Color.Cyan).align(Alignment.CenterStart), color = colortext, fontSize = 50.sp, fontFamily = FontFamily.Serif)
            Text(text = "5", Modifier.background(color = Color.Yellow).align(Alignment.Center), color = colortext, fontSize = 50.sp, fontFamily = FontFamily.Serif)
            Text(text = "6", Modifier.background(color = Color.Green).align(Alignment.CenterEnd), color = colortext, fontSize = 50.sp, fontFamily = FontFamily.Serif)
            Text(text = "7", Modifier.background(color = Color(0xFFFA653E)).align(Alignment.BottomStart), color = colortext, fontSize = 50.sp, fontFamily = FontFamily.Serif)
            Text(text = "8", Modifier.background(color = Color(0xFF8241DC)).align(Alignment.BottomCenter), color = colortext, fontSize = 50.sp, fontFamily = FontFamily.Serif)
            Text(text = "9", Modifier.background(color = Color.LightGray).align(Alignment.BottomEnd), color = colortext, fontSize = 50.sp, fontFamily = FontFamily.Serif)
        }

    }
}