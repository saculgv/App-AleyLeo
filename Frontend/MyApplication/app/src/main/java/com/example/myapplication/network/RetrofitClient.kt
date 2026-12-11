package com.example.myapplication.network

import android.content.Context
import com.google.gson.Gson
import okhttp3.OkHttpClient
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException

object RetrofitClient {

    private const val BASE_URL = "http://10.0.2.2:8080/"

    @Volatile
    private var api: ApiService? = null

    fun api(context: Context): ApiService {
        return api ?: synchronized(this) {
            api ?: crear(SesionManager.get(context)).also { api = it }
        }
    }

    private fun crear(sesion: SesionManager): ApiService {
        val cliente = OkHttpClient.Builder()
            .addInterceptor { cadena ->
                val original = cadena.request()
                val token = sesion.token
                val esAuth = original.url().encodedPath().startsWith("/api/auth")

                val peticion = if (token != null && !esAuth) {
                    original.newBuilder()
                        .header("Authorization", "Bearer $token")
                        .build()
                } else {
                    original
                }
                cadena.proceed(peticion)
            }
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(cliente)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}

fun Throwable.mensajeDeError(): String {
    return when (this) {
        is HttpException -> {
            val cuerpo = response()?.errorBody()?.string()
            val mensaje = try {
                Gson().fromJson(cuerpo, ErrorApi::class.java)?.mensaje
            } catch (e: Exception) {
                null
            }
            mensaje ?: if (code() == 401 || code() == 403) {
                "Tu sesión expiró. Vuelve a iniciar sesión."
            } else {
                "Error del servidor (${code()})"
            }
        }
        is IOException -> "No se pudo conectar con el servidor"
        else -> "Ocurrió un error inesperado"
    }
}
