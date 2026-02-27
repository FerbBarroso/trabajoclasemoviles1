package com.example.moviles.listas

import android.util.Log
import android.widget.ListView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviles.R
import java.nio.file.WatchEvent


@Preview(showBackground = true)
@Composable

fun ListView(){
    Column(modifier = Modifier.fillMaxSize()) {
        val productVM = ProductViewModel()
        var estado by remember { mutableStateOf(0) }
        fun cambioColor(): Color {
           return if(estado == 0) Color.Black else Color.White
        }
        LazyColumn (modifier = Modifier.background(cambioColor()).padding(30.dp)){
            item {
                Text(text="hola")
            }
            items(productVM.getProducts()){ producto ->
                ProductView(producto, selected = {
                    Log.d("EVENTO", "probando evento del producto")
                    estado = 1
                })
            }
            item {
                Text(text="adios")
            }
        }
    }
}

