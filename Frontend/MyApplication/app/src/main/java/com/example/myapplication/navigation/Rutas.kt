package com.example.myapplication.navigation

object Rutas {
    const val LOGIN = "login"
    const val REGISTRO = "registro"

    const val INICIO = "inicio"
    const val PRODUCTOS = "productos/{categoriaId}"
    const val DETALLE = "detalle/{productoId}"
    const val FAVORITOS = "favoritos"
    const val CARRO = "carro"

    const val SOLICITUD = "solicitud"
    const val CONFIRMACION = "confirmacion"

    const val PEDIDOS = "pedidos"

    const val ADMIN_PEDIDOS = "admin_pedidos"
    const val ADMIN_STOCK = "admin_stock"

    const val QR = "qr"

    fun productos(categoriaId: Int) = "productos/$categoriaId"
    fun detalle(productoId: Int) = "detalle/$productoId"
}
