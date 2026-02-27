package com.example.moviles.Juego2048

import android.R.string
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Cached
import androidx.compose.material.icons.outlined.CreateNewFolder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviles.R

@Preview(showBackground =  true)
@Composable
fun PantallaScore() {
    /*Función para la Pantalla Principal de Score*/
    Column(
        modifier = Modifier.fillMaxSize().background(color = Color(0xFFFAF8EF)).padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
        /*spacedBy tiene una función similar a Spacer, pero este es para dar un espaciado uniforme*/
    ) {
        /*Primera Fila "2048" e Íconos*/
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Ícono de Menú",
                tint = Color(color = 0xFF756452),
                modifier = Modifier.size(35.dp)
            )
            Text(
                text = "2048",
                fontSize = 45.sp,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                color = Color(color = 0xFF756452)
            )
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = "Ícono de Reiniciar",
                tint = Color(color = 0xFF756452),
                modifier = Modifier.size(35.dp)
            )
        }
        /*Segunda Fila con Score y Best Score*/
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            /*Caja de Score*/
            Box(
                modifier = Modifier
                    .height(50.dp)
                    .background(color = Color(0xFFEAE7DA), shape = RoundedCornerShape(18.dp))
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(50.dp)
                ) {
                    Text(
                        text = "SCORE",
                        color = Color(0xFFA79A89),
                        fontSize = 16.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "1692",
                        color = Color(0xFFA79A89),
                        fontSize = 20.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.ExtraBold,
                    )
                }
            }
            /*Caja de Best Score*/
            Box(
                modifier = Modifier
                    .height(50.dp)
                    .background(color = Color(0xFFFAF8EF), shape = RoundedCornerShape(18.dp))
                    .border(
                        width = 2.5.dp,
                        color = Color(0xFFEAE7DA),
                        shape = RoundedCornerShape(20.dp)
                    )
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(50.dp)
                ) {
                    Text(
                        text = "BEST",
                        color = Color(0xFFA79A89),
                        fontSize = 16.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "7000",
                        color = Color(0xFFA79A89),
                        fontSize = 20.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.ExtraBold,
                    )
                }
            }
        }
        /*Spacer(Modifier.height(height = 25.dp))*/
        /*Caja Grande Central*/
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .background(color = Color(0xFF9C8777), shape = RoundedCornerShape(12.dp))
                .aspectRatio(1f)
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
                    .padding(7.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InsideBox(numeroVisible = "4", colorFondo = Color(0xFFEBD9B6), colorTexto = Color(0xFF756452))
                    InsideBox(numeroVisible = "32", colorFondo = Color(0xFFF27B5D))
                    InsideBox(numeroVisible = "8", colorFondo = Color(0xfff1ae73))
                    InsideBox(numeroVisible = "32", colorFondo = Color(0xFFF27B5D))
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InsideBox(numeroVisible = "", colorFondo = Color(0xFFC2A59D))
                    InsideBox(numeroVisible = "16", colorFondo = Color(0xFFF58E62))
                    InsideBox(numeroVisible = "64", colorFondo = Color(0xFFF1603D))
                    InsideBox(numeroVisible = "4", colorFondo = Color(0xFFEBD9B6), colorTexto = Color(0xFF756452))
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InsideBox(numeroVisible = "", colorFondo = Color(0xFFC2A59D))
                    InsideBox(numeroVisible = "2", colorFondo = Color(0xFFEEE4DA), colorTexto = Color(0xFF756452))
                    InsideBox(numeroVisible = "128", colorFondo = Color(0xFFF3CF57))
                    InsideBox(numeroVisible = "64", colorFondo = Color(0xFFF1603D))
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InsideBox(numeroVisible = "", colorFondo = Color(0xFFC2A59D))
                    InsideBox(numeroVisible = "", colorFondo = Color(0xFFC2A59D))
                    InsideBox(numeroVisible = "8", colorFondo = Color(0xfff1ae73))
                    InsideBox(numeroVisible = "", colorFondo = Color(0xFFC2A59D))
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
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFFBAAC9A), shape = RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ArrowBack,
                            contentDescription = "Ícono de Regresar",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Box(
                            modifier = Modifier.width(15.dp).height(3.dp)
                                .background(Color(0xFF9E9286))
                        )
                        Box(
                            modifier = Modifier.width(15.dp).height(3.dp)
                                .background(Color(0xFF9E9286))
                        )
                    }
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFFBAAC9A), shape = RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Cached,
                            contentDescription = "Ícono de Cambiar",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Box(
                            modifier = Modifier.width(15.dp).height(3.dp)
                                .background(Color(0xFF9E9286))
                        )
                        Box(
                            modifier = Modifier.width(15.dp).height(3.dp)
                                .background(Color(0xFFD4CDBE))
                        )
                    }
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFFDCD5C6), shape = RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Apps,
                            contentDescription = "Ícono de Menú",
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Box(
                            modifier = Modifier.width(15.dp).height(3.dp)
                                .background(Color(0xFFD4CDBE))
                        )
                        Box(
                            modifier = Modifier.width(15.dp).height(3.dp)
                                .background(Color(0xFFD4CDBE))
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RowScope.InsideBox(
    /*Usar RowScope por buenas prácticas ayuda a solo llamar a la función en Filas*/
    numeroVisible: String,
    colorFondo: Color,
    colorTexto: Color = Color.White
){
    Box(
        modifier = Modifier
            .fillMaxHeight()
            .weight(1f)
            .background(colorFondo, shape = RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        if(numeroVisible.isNotEmpty()){
            Text(
                text = numeroVisible,
                color = colorTexto,
                fontSize = 35.sp,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
            )
        }
    }
}