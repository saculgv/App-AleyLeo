package com.example.myapplication.model

data class Categoria(
    val id: Int,
    val nombre: String,
    val emoji: String
)

data class Producto(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val materiales: String,
    val precio: Int,
    val categoriaId: Int,
    val emoji: String,
    val stock: Int
)
