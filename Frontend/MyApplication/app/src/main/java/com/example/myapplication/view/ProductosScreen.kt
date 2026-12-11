package com.example.myapplication.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.CatalogoViewModel
import com.example.myapplication.viewmodel.FavoritoViewModel

@Composable
fun ProductosScreen(
    categoriaId: Int,
    catalogoVm: CatalogoViewModel,
    favoritoVm: FavoritoViewModel,
    onProducto: (Int) -> Unit,
    onVolver: () -> Unit
) {
    val categorias by catalogoVm.categorias.collectAsState()
    val categoria = categorias.find { it.id == categoriaId }
    val todos by catalogoVm.productos.collectAsState()
    val productos = todos.filter { it.categoriaId == categoriaId }
    val favoritos by favoritoVm.favoritos.collectAsState()

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onVolver) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
                Text(
                    text = categoria?.nombre ?: "Productos",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            LazyColumn(
                modifier = Modifier.padding(top = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items = productos, key = { it.id }) { producto ->
                    TarjetaProducto(
                        producto = producto,
                        esFavorito = favoritos.any { it.productoId == producto.id },
                        onClick = { onProducto(producto.id) },
                        onFavorito = { favoritoVm.alternar(producto.id) }
                    )
                }
            }
        }
    }
}
