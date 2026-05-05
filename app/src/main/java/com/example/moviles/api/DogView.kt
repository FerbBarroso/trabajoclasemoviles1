package com.example.moviles.api

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import coil3.compose.AsyncImage

/*@Composable
fun DogView(dogViewModel: DogViewModel){
    var razaEscrita by remember {
        mutableStateOf("")
    }
    val imagenes by dogViewModel.images.collectAsState()
    Column(modifier = Modifier.fillMaxSize()) {
        Text(text="El cachorro de hoy es:")
        TextField(razaEscrita, onValueChange = {
            razaEscrita = it
        })
        Button(onClick = {
           dogViewModel.fetchImagesList(razaEscrita)
        }) {

            Text("Mostrar imagen")
        }
        LazyColumn() {
            items(imagenes){
                Text(text = it)
                AsyncImage(
                    model = dogViewModel.url,
                    contentDescription = null,
                )
            }
        }

    }
}*/