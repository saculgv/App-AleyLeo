package com.example.myapplication.network

import android.content.Context
import com.example.myapplication.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SesionManager private constructor(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences("sesion", Context.MODE_PRIVATE)

    private val _usuario = MutableStateFlow(leerUsuario())
    val usuario: StateFlow<Usuario?> = _usuario

    val token: String?
        get() = prefs.getString("token", null)

    fun guardar(respuesta: AuthResponse) {
        prefs.edit()
            .putString("token", respuesta.token)
            .putInt("id", respuesta.id.toInt())
            .putString("nombre", respuesta.nombre)
            .putString("mail", respuesta.mail)
            .putString("direccion", respuesta.direccion)
            .putString("rol", respuesta.rol)
            .apply()
        _usuario.value = respuesta.aUsuario()
    }

    fun cerrar() {
        prefs.edit().clear().apply()
        _usuario.value = null
    }

    private fun leerUsuario(): Usuario? {
        if (prefs.getString("token", null) == null) return null
        return Usuario(
            id = prefs.getInt("id", 0),
            nombre = prefs.getString("nombre", "") ?: "",
            mail = prefs.getString("mail", "") ?: "",
            direccion = prefs.getString("direccion", "") ?: "",
            rol = prefs.getString("rol", "CLIENTE") ?: "CLIENTE"
        )
    }

    companion object {
        @Volatile
        private var INSTANCE: SesionManager? = null

        fun get(context: Context): SesionManager {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: SesionManager(context).also { INSTANCE = it }
            }
        }
    }
}
