package com.example.myapplication.repository

import com.example.myapplication.dao.FavoritoDao
import com.example.myapplication.model.Favorito
import kotlinx.coroutines.flow.Flow

class FavoritoRepository(
    private val favoritoDao: FavoritoDao
) {
    fun favoritos(usuarioId: Int): Flow<List<Favorito>> {
        return favoritoDao.favoritosListar(usuarioId)
    }

    suspend fun favoritoAgregar(favorito: Favorito) {
        favoritoDao.favoritoAgregar(favorito)
    }

    suspend fun favoritoQuitar(favorito: Favorito) {
        favoritoDao.favoritoQuitar(favorito)
    }
}
