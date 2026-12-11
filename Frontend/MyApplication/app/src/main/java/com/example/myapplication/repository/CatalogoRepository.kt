package com.example.myapplication.repository

import com.example.myapplication.model.Categoria
import com.example.myapplication.model.Producto
import com.example.myapplication.network.ApiService
import com.example.myapplication.network.StockBody
import com.example.myapplication.network.aCategoria
import com.example.myapplication.network.aProducto

class CatalogoRepository(
    private val api: ApiService
) {
    suspend fun categorias(): List<Categoria> {
        return api.categorias().map { it.aCategoria() }
    }

    suspend fun productos(): List<Producto> {
        return api.productos().map { it.aProducto() }
    }

    suspend fun ajustarStock(id: Int, cantidad: Int) {
        api.ajustarStock(id, StockBody(cantidad))
    }
}
