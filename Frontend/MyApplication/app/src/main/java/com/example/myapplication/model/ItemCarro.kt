package com.example.myapplication.model

import androidx.room.Entity

@Entity(tableName = "carro", primaryKeys = ["usuarioId", "productoId"])
data class ItemCarro(
    val usuarioId: Int,
    val productoId: Int,
    val cantidad: Int
)
