package com.example.myapplication.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.model.ItemCarro
import kotlinx.coroutines.flow.Flow

@Dao
interface CarroDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun itemGuardar(item: ItemCarro)

    @Delete
    suspend fun itemQuitar(item: ItemCarro)

    @Query("DELETE FROM carro WHERE usuarioId = :usuarioId")
    suspend fun carroVaciar(usuarioId: Int)

    @Query("SELECT * FROM carro WHERE usuarioId = :usuarioId")
    fun carroListar(usuarioId: Int): Flow<List<ItemCarro>>
}
