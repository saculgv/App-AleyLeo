package com.example.myapplication.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.navigation.Rutas
import com.example.myapplication.viewmodel.CatalogoViewModel
import com.example.myapplication.viewmodel.FavoritoViewModel

@Composable
fun FavoritosScreen(
    catalogoVm: CatalogoViewModel,
    favoritoVm: FavoritoViewModel,
    onProducto: (Int) -> Unit,
    irA: (String) -> Unit
) {
    val favoritos by favoritoVm.favoritos.collectAsState()

    val todos by catalogoVm.productos.collectAsState()
    val productos = todos.filter { producto ->
        favoritos.any { it.productoId == producto.id }
    }

    Scaffold(
        bottomBar = { BarraInferior(Rutas.FAVORITOS, irA) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Titulo("Mis favoritos")

            if (productos.isEmpty()) {
                Text("Aún no tienes favoritos. Toca el corazón en un producto.")
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(items = productos, key = { it.id }) { producto ->
                    TarjetaProducto(
                        producto = producto,
                        esFavorito = true,
                        onClick = { onProducto(producto.id) },
                        onFavorito = { favoritoVm.alternar(producto.id) }
                    )
                }
            }
        }
    }
}
