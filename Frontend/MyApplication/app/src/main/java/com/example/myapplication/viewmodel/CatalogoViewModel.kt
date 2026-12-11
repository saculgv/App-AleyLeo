package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Categoria
import com.example.myapplication.model.Producto
import com.example.myapplication.network.RetrofitClient
import com.example.myapplication.network.mensajeDeError
import com.example.myapplication.repository.CatalogoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CatalogoViewModel(application: Application)
    : AndroidViewModel(application) {
    private val repository = CatalogoRepository(RetrofitClient.api(application))

    private val _categorias = MutableStateFlow<List<Categoria>>(emptyList())
    val categorias: StateFlow<List<Categoria>> = _categorias

    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        cargar()
    }

    fun cargar() {
        viewModelScope.launch {
            try {
                _categorias.value = repository.categorias()
                _productos.value = repository.productos()
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.mensajeDeError()
            }
        }
    }

    fun categoria(id: Int): Categoria? = _categorias.value.find { it.id == id }

    fun sumarStock(productoId: Int, cantidad: Int) {
        viewModelScope.launch {
            try {
                repository.ajustarStock(productoId, cantidad)
                cargar()
            } catch (e: Exception) {
                _error.value = e.mensajeDeError()
            }
        }
    }
}
