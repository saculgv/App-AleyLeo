package com.example.myapplication.repository

import com.example.myapplication.network.ApiService
import com.example.myapplication.network.LoginBody
import com.example.myapplication.network.RegistroBody
import com.example.myapplication.network.SesionManager

class UsuarioRepository(
    private val api: ApiService,
    private val sesion: SesionManager
) {
    suspend fun login(mail: String, pass: String) {
        sesion.guardar(api.login(LoginBody(mail, pass)))
    }

    suspend fun registrar(nombre: String, mail: String, pass: String, direccion: String) {
        sesion.guardar(api.registro(RegistroBody(nombre, mail, pass, direccion)))
    }

    fun cerrarSesion() {
        sesion.cerrar()
    }
}
