package com.example.moviles.listas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviles.R

@Preview(showBackground = true)
@Composable
fun ProductPreview(){
    val computadora = ProductModel(imagen = R.drawable.mac, nombre = "Macbook", calificacion = 5.0f, precio = 15000, entrega = "Sábado")
    ProductView(computadora){

    }
}
@Composable
fun ProductView(producto: ProductModel, selected: () -> Unit){
    var agregado by remember { mutableStateOf(value = false) }
    var resultado by remember { mutableStateOf(value = "") }

    fun addToCart(){
        agregado = !agregado
        if(agregado){
            resultado="Agregaste ${producto.nombre} al carrito"
        } else{
            resultado=""
        }
    }

    // var imagen: Int = R.drawable.snupi
    // var nombre: String = "Snoopy"
   // var calificacion: Float = 5.0f
    // var precio: Int= 15000
    // var entrega: String = "Sábado"
    Card(modifier = Modifier.fillMaxWidth().padding(10.dp), colors = CardDefaults.cardColors(Color.LightGray)) {
        Column(modifier = Modifier.fillMaxWidth()) {
        Row() {
            Image(painter = painterResource(id = producto.imagen),
                contentDescription = "Macbook",
                modifier = Modifier.size(120.dp).align(Alignment.CenterVertically))
            Column(modifier = Modifier.padding(5.dp)) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = producto.nombre,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium)
                Text(text = "${producto.calificacion} estrellas",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal)
                Text(text = "$${producto.precio}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Normal)
                Text(text = producto.entrega,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))
                Button(onClick = {addToCart()
                                 selected()}, colors = ButtonDefaults.buttonColors(containerColor = Color.Yellow, contentColor = Color.Black)) {
                    Text("Agregar al carrito")
                }
            }
        }
    }
        Text(resultado)
    }
}