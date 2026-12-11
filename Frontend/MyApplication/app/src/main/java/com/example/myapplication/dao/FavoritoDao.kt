package com.example.myapplication.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.model.Favorito
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoritoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun favoritoAgregar(favorito: Favorito)

    @Delete
    suspend fun favoritoQuitar(favorito: Favorito)

    @Query("SELECT * FROM favorito WHERE usuarioId = :usuarioId")
    fun favoritosListar(usuarioId: Int): Flow<List<Favorito>>
}
