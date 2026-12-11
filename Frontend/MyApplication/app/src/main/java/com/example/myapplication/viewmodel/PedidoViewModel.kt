package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.ItemCarro
import com.example.myapplication.model.Pedido
import com.example.myapplication.network.RetrofitClient
import com.example.myapplication.network.mensajeDeError
import com.example.myapplication.repository.PedidoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PedidoViewModel(application: Application)
    : AndroidViewModel(application) {
    private val repository = PedidoRepository(RetrofitClient.api(application))

    private val _pedidos = MutableStateFlow<List<Pedido>>(emptyList())
    val pedidos: StateFlow<List<Pedido>> = _pedidos

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun cargarMios() {
        viewModelScope.launch {
            try {
                _pedidos.value = repository.misPedidos()
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.mensajeDeError()
            }
        }
    }

    fun cargarTodos() {
        viewModelScope.launch {
            try {
                _pedidos.value = repository.todosLosPedidos()
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.mensajeDeError()
            }
        }
    }

    fun generar(
        direccion: String,
        items: List<ItemCarro>,
        onOk: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                repository.crear(direccion, items)
                _error.value = null
                onOk()
            } catch (e: Exception) {
                _error.value = e.mensajeDeError()
            }
        }
    }

    fun cambiarEstado(id: Int, estado: String) {
        viewModelScope.launch {
            try {
                repository.cambiarEstado(id, estado)
                cargarTodos()
            } catch (e: Exception) {
                _error.value = e.mensajeDeError()
            }
        }
    }

    fun limpiar() {
        _pedidos.value = emptyList()
        _error.value = null
    }

    fun limpiarError() {
        _error.value = null
    }
}
