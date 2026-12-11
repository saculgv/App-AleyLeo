package com.example.myapplication.network

import com.example.myapplication.model.Categoria
import com.example.myapplication.model.Pedido
import com.example.myapplication.model.Producto
import com.example.myapplication.model.Usuario

data class RegistroBody(
    val nombre: String,
    val mail: String,
    val password: String,
    val direccion: String
)

data class LoginBody(
    val mail: String,
    val password: String
)

data class AuthResponse(
    val token: String,
    val id: Long,
    val nombre: String,
    val mail: String,
    val direccion: String,
    val rol: String
)

data class CategoriaApi(
    val id: Long,
    val nombre: String,
    val emoji: String?
)

data class ProductoApi(
    val id: Long,
    val nombre: String,
    val descripcion: String?,
    val materiales: String?,
    val precio: Int,
    val stock: Int,
    val emoji: String?,
    val categoria: CategoriaApi
)

data class ItemPedidoBody(
    val productoId: Long,
    val cantidad: Int
)

data class PedidoBody(
    val direccion: String,
    val items: List<ItemPedidoBody>
)

data class EstadoBody(val estado: String)

data class StockBody(val cantidad: Int)

data class DetalleApi(
    val productoId: Long,
    val productoNombre: String,
    val cantidad: Int,
    val precioUnitario: Int
)

data class PedidoApi(
    val id: Long,
    val fecha: String,
    val total: Int,
    val direccion: String,
    val estado: String,
    val cliente: String,
    val detalles: List<DetalleApi>
)

data class ErrorApi(
    val status: Int,
    val mensaje: String
)

fun AuthResponse.aUsuario() = Usuario(id.toInt(), nombre, mail, direccion, rol)

fun CategoriaApi.aCategoria() = Categoria(id.toInt(), nombre, emoji ?: "")

fun ProductoApi.aProducto() = Producto(
    id = id.toInt(),
    nombre = nombre,
    descripcion = descripcion ?: "",
    materiales = materiales ?: "",
    precio = precio,
    categoriaId = categoria.id.toInt(),
    emoji = emoji ?: "",
    stock = stock
)

fun PedidoApi.aPedido() = Pedido(
    id = id.toInt(),
    fecha = fecha.replace("T", " ").take(16),
    total = total,
    direccion = direccion,
    resumen = detalles.joinToString("\n") { "${it.productoNombre} x${it.cantidad}" },
    estado = estado.replace("_", " "),
    cliente = cliente
)
