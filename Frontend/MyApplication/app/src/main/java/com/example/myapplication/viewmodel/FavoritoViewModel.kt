package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.database.AppDatabase
import com.example.myapplication.model.Favorito
import com.example.myapplication.network.SesionManager
import com.example.myapplication.repository.FavoritoRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class FavoritoViewModel(application: Application)
    : AndroidViewModel(application) {
    private val repository: FavoritoRepository
    private val sesion = SesionManager.get(application)

    val favoritos: StateFlow<List<Favorito>>

    init {
        val favoritoDao = AppDatabase
            .getDatabase(application)
            .favoritoDao()

        repository = FavoritoRepository(favoritoDao)

        favoritos = sesion.usuario
            .flatMapLatest { usuario -> repository.favoritos(usuario?.id ?: 0) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
    }

    fun alternar(productoId: Int) {
        val usuarioId = sesion.usuario.value?.id ?: return

        viewModelScope.launch {
            val favorito = Favorito(usuarioId, productoId)

            if (favoritos.value.any { it.productoId == productoId }) {
                repository.favoritoQuitar(favorito)
            } else {
                repository.favoritoAgregar(favorito)
            }
        }
    }
}
