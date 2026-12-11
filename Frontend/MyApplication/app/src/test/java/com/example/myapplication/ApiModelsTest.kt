package com.example.myapplication

import com.example.myapplication.network.CategoriaApi
import com.example.myapplication.network.DetalleApi
import com.example.myapplication.network.PedidoApi
import com.example.myapplication.network.ProductoApi
import com.example.myapplication.network.aPedido
import com.example.myapplication.network.aProducto
import org.junit.Assert.assertEquals
import org.junit.Test

class ApiModelsTest {

    @Test
    fun pedidoConvierteEstadoFechaYResumen() {
        val api = PedidoApi(
            id = 7,
            fecha = "2026-11-24T17:02:11.123456",
            total = 31980,
            direccion = "Calle 1",
            estado = "EN_PREPARACION",
            cliente = "Ana",
            detalles = listOf(
                DetalleApi(1, "Jarrón", 2, 15990)
            )
        )

        val pedido = api.aPedido()

        assertEquals(7, pedido.id)
        assertEquals("EN PREPARACION", pedido.estado)
        assertEquals("2026-11-24 17:02", pedido.fecha)
        assertEquals("Jarrón x2", pedido.resumen)
    }

    @Test
    fun productoTomaLaCategoriaDelBackend() {
        val api = ProductoApi(
            id = 3,
            nombre = "Poncho",
            descripcion = null,
            materiales = null,
            precio = 45990,
            stock = 5,
            emoji = "🧥",
            categoria = CategoriaApi(2, "Textiles", "🧶")
        )

        val producto = api.aProducto()

        assertEquals(2, producto.categoriaId)
        assertEquals("", producto.descripcion)
        assertEquals(5, producto.stock)
    }
}
