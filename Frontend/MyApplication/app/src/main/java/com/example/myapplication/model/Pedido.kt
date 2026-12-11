package com.example.myapplication.model

data class Pedido(
    val id: Int,
    val fecha: String,
    val total: Int,
    val direccion: String,
    val resumen: String,
    val estado: String,
    val cliente: String
)
