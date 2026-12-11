package com.example.myapplication.repository

import com.example.myapplication.dao.CarroDao
import com.example.myapplication.model.ItemCarro
import kotlinx.coroutines.flow.Flow

class CarroRepository(
    private val carroDao: CarroDao
) {
    fun items(usuarioId: Int): Flow<List<ItemCarro>> {
        return carroDao.carroListar(usuarioId)
    }

    suspend fun itemGuardar(item: ItemCarro) {
        carroDao.itemGuardar(item)
    }

    suspend fun itemQuitar(item: ItemCarro) {
        carroDao.itemQuitar(item)
    }

    suspend fun carroVaciar(usuarioId: Int) {
        carroDao.carroVaciar(usuarioId)
    }
}
