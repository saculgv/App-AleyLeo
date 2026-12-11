package com.example.myapplication.network

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @POST("api/auth/registro")
    suspend fun registro(@Body body: RegistroBody): AuthResponse

    @POST("api/auth/login")
    suspend fun login(@Body body: LoginBody): AuthResponse

    @GET("api/categorias")
    suspend fun categorias(): List<CategoriaApi>

    @GET("api/productos")
    suspend fun productos(): List<ProductoApi>

    @PATCH("api/productos/{id}/stock")
    suspend fun ajustarStock(@Path("id") id: Int, @Body body: StockBody): ProductoApi

    @POST("api/pedidos")
    suspend fun crearPedido(@Body body: PedidoBody): PedidoApi

    @GET("api/pedidos/mios")
    suspend fun misPedidos(): List<PedidoApi>

    @GET("api/pedidos")
    suspend fun todosLosPedidos(): List<PedidoApi>

    @PATCH("api/pedidos/{id}/estado")
    suspend fun cambiarEstado(@Path("id") id: Int, @Body body: EstadoBody): PedidoApi
}
