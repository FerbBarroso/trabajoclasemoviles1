package com.example.moviles.listas

import com.example.moviles.R

class ProductViewModel {
    fun getProducts(): List<ProductModel>{
        var productList = mutableListOf<ProductModel>()
        productList.add(ProductModel(imagen = R.drawable.mac, nombre = "Macbook", calificacion = 5.0f, precio = 15000, entrega = "Sábado"))
        productList.add(ProductModel(imagen = R.drawable.snupi, nombre = "Snoopy", calificacion = 4.5f, precio = 250, entrega = "Martes"))
        productList.add(ProductModel(imagen = R.drawable.snoopy, nombre = "Pintura", calificacion = 4.2f, precio = 25000, entrega = "Jueves"))
        productList.add(ProductModel(imagen = R.drawable.mac, nombre = "Macbook", calificacion = 5.0f, precio = 15000, entrega = "Sábado"))
        productList.add(ProductModel(imagen = R.drawable.snupi, nombre = "Snoopy", calificacion = 4.5f, precio = 250, entrega = "Martes"))
        productList.add(ProductModel(imagen = R.drawable.snoopy, nombre = "Pintura", calificacion = 4.2f, precio = 25000, entrega = "Jueves"))
        productList.add(ProductModel(imagen = R.drawable.mac, nombre = "Macbook", calificacion = 5.0f, precio = 15000, entrega = "Sábado"))
        productList.add(ProductModel(imagen = R.drawable.snupi, nombre = "Snoopy", calificacion = 4.5f, precio = 250, entrega = "Martes"))
        productList.add(ProductModel(imagen = R.drawable.snoopy, nombre = "Pintura", calificacion = 4.2f, precio = 25000, entrega = "Jueves"))
        productList.add(ProductModel(imagen = R.drawable.mac, nombre = "Macbook", calificacion = 5.0f, precio = 15000, entrega = "Sábado"))
        return productList
    }
}