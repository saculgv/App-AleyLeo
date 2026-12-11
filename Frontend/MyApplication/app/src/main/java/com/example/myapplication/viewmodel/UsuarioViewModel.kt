package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Usuario
import com.example.myapplication.network.RetrofitClient
import com.example.myapplication.network.SesionManager
import com.example.myapplication.network.mensajeDeError
import com.example.myapplication.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UsuarioViewModel(application: Application)
    : AndroidViewModel(application) {
    private val repository: UsuarioRepository

    val usuarioActual: StateFlow<Usuario?>

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        val sesion = SesionManager.get(application)
        val api = RetrofitClient.api(application)

        repository = UsuarioRepository(api, sesion)
        usuarioActual = sesion.usuario
    }

    fun registrar(
        nombre: String,
        mail: String,
        pass: String,
        direccion: String,
        onOk: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                repository.registrar(nombre, mail, pass, direccion)
                _error.value = null
                onOk()
            } catch (e: Exception) {
                _error.value = e.mensajeDeError()
            }
        }
    }

    fun login(mail: String, pass: String, onOk: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.login(mail, pass)
                _error.value = null
                onOk()
            } catch (e: Exception) {
                _error.value = e.mensajeDeError()
            }
        }
    }

    fun cerrarSesion() {
        repository.cerrarSesion()
    }

    fun limpiarError() {
        _error.value = null
    }
}
