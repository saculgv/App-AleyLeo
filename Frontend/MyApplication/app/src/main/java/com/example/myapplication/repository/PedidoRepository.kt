package com.example.myapplication.repository

import com.example.myapplication.model.ItemCarro
import com.example.myapplication.model.Pedido
import com.example.myapplication.network.ApiService
import com.example.myapplication.network.EstadoBody
import com.example.myapplication.network.ItemPedidoBody
import com.example.myapplication.network.PedidoBody
import com.example.myapplication.network.aPedido

class PedidoRepository(
    private val api: ApiService
) {
    suspend fun crear(direccion: String, items: List<ItemCarro>) {
        val cuerpo = PedidoBody(
            direccion = direccion,
            items = items.map { ItemPedidoBody(it.productoId.toLong(), it.cantidad) }
        )
        api.crearPedido(cuerpo)
    }

    suspend fun misPedidos(): List<Pedido> {
        return api.misPedidos().map { it.aPedido() }
    }

    suspend fun todosLosPedidos(): List<Pedido> {
        return api.todosLosPedidos().map { it.aPedido() }
    }

    suspend fun cambiarEstado(id: Int, estado: String) {
        api.cambiarEstado(id, EstadoBody(estado.replace(" ", "_")))
    }
}
