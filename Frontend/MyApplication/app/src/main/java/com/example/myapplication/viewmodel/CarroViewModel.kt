package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.database.AppDatabase
import com.example.myapplication.model.ItemCarro
import com.example.myapplication.network.SesionManager
import com.example.myapplication.repository.CarroRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class CarroViewModel(application: Application)
    : AndroidViewModel(application) {
    private val repository: CarroRepository
    private val sesion = SesionManager.get(application)

    val items: StateFlow<List<ItemCarro>>

    init {
        val carroDao = AppDatabase
            .getDatabase(application)
            .carroDao()

        repository = CarroRepository(carroDao)

        items = sesion.usuario
            .flatMapLatest { usuario -> repository.items(usuario?.id ?: 0) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
    }

    fun agregar(productoId: Int) {
        val usuarioId = sesion.usuario.value?.id ?: return

        viewModelScope.launch {
            val existente = items.value.find { it.productoId == productoId }
            val cantidad = (existente?.cantidad ?: 0) + 1

            repository.itemGuardar(ItemCarro(usuarioId, productoId, cantidad))
        }
    }

    fun cambiarCantidad(item: ItemCarro, cambio: Int) {
        viewModelScope.launch {
            val nueva = item.cantidad + cambio

            if (nueva <= 0) {
                repository.itemQuitar(item)
            } else {
                repository.itemGuardar(item.copy(cantidad = nueva))
            }
        }
    }

    fun quitar(item: ItemCarro) {
        viewModelScope.launch {
            repository.itemQuitar(item)
        }
    }

    fun vaciar() {
        val usuarioId = sesion.usuario.value?.id ?: return

        viewModelScope.launch {
            repository.carroVaciar(usuarioId)
        }
    }
}
