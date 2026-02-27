package com.example.moviles.Ejercicios

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviles.R

@Preview(showBackground = true)
@Composable
fun Perfil() {
    var nombreNegocio by remember { mutableStateOf("Multiservicios Castan:\nSoluciones para tu hogar en\nTampico") }
    var textoDescripcion by remember { mutableStateOf("En Multiservicios Castan ofrecemos todo tipo de servicios para \n el mantenimiento y reparación del hogar en Tampico, \n Tamaulipas. Desde aire acondicionado, pintura, plomería y \n electricidad, hasta albañilería, herrería e impermeabilizado.") }
    var estaSiguiendo by remember { mutableStateOf(false) }
    var imagenPerfilActual by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF1E1E1E))) {
        // Encabezado con Banner e Imagen de Perfil sobrepuesta
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.BottomCenter) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.fillMaxWidth().height(12.dp).background(Color(0xFFE65100)))
                Box(modifier = Modifier.fillMaxWidth().height(70.dp).background(Color(0xFF1565C0))) {
                    Image(
                        painter = painterResource(R.drawable.snupi),
                        contentDescription = "Banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Box(modifier = Modifier.fillMaxWidth().height(2.dp).background(Color.White))
                Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(Color(0xFF1565C0)))
                Spacer(modifier = Modifier.height(80.dp))
            }

            Box(
                modifier = Modifier.size(160.dp).clip(CircleShape).background(Color.White)
                    .border(3.dp, Color(0xFF1E1E1E), CircleShape).padding(4.dp)
                    .clickable { imagenPerfilActual = !imagenPerfilActual },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(if (imagenPerfilActual) R.drawable.snoopy else R.drawable.mac),
                    contentDescription = "Logotipo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize().clip(CircleShape)
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth().padding(top = 15.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = nombreNegocio,
                onValueChange = { nombreNegocio = it },
                textStyle = TextStyle(color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center),
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Text(text = "128 seguidores • 1 seguidos", color = Color.Gray, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(20.dp))

            // Fila de Botones de Acción
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                BotonAccion(Icons.Default.Email, "Mensaje", Color(0xFF1565C0)) {
                    textoDescripcion = "Estamos trabajando en nuestra nueva plataforma digital para brindarte una experiencia mejorada."
                }
                BotonAccion(Icons.Default.Add, if (estaSiguiendo) "Siguiendo" else "Seguir", Color(0xFF3B3D3E)) {
                    estaSiguiendo = !estaSiguiendo
                }
                BotonAccion(Icons.Default.Search, "Buscar", Color(0xFF3B3D3E)) {}
            }

            Spacer(modifier = Modifier.height(25.dp))
            Text(text = textoDescripcion, color = Color(0xFFB0B0B0), fontSize = 14.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 4.dp))
            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AddCircle, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "Pintura de casas", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 7.sp)
            }

            // Editor rápido de nombre al final
            Row(modifier = Modifier.padding(top = 12.dp, start = 8.dp).fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                Text("Cambiar nombre de negocio: ", color = Color.Gray, fontSize = 10.sp)
                BasicTextField(
                    value = nombreNegocio,
                    onValueChange = { nombreNegocio = it },
                    singleLine = true,
                    textStyle = TextStyle(color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}

@Composable
fun BotonAccion(icono: androidx.compose.ui.graphics.vector.ImageVector, texto: String, colorBase: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier.height(40.dp).background(colorBase, RoundedCornerShape(8.dp))
            .padding(horizontal = 15.dp).clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icono, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = texto, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}

