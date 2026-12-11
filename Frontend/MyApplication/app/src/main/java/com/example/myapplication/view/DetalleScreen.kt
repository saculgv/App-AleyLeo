package com.example.myapplication.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.CarroViewModel
import com.example.myapplication.viewmodel.CatalogoViewModel
import com.example.myapplication.viewmodel.FavoritoViewModel

@Composable
fun DetalleScreen(
    productoId: Int,
    catalogoVm: CatalogoViewModel,
    favoritoVm: FavoritoViewModel,
    carroVm: CarroViewModel,
    onVolver: () -> Unit
) {
    val todos by catalogoVm.productos.collectAsState()
    val producto = todos.find { it.id == productoId }
    val favoritos by favoritoVm.favoritos.collectAsState()
    var mensaje by remember { mutableStateOf("") }
    val itemsCarro by carroVm.items.collectAsState()

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onVolver) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }

                if (producto != null) {
                    val esFavorito = favoritos.any { it.productoId == producto.id }
                    IconButton(onClick = { favoritoVm.alternar(producto.id) }) {
                        Icon(
                            imageVector = if (esFavorito) Icons.Filled.Favorite
                            else Icons.Filled.FavoriteBorder,
                            contentDescription = "Favorito"
                        )
                    }
                }
            }

            if (producto == null) {
                Text("Producto no encontrado")
            } else {
                ImagenProducto(emoji = producto.emoji, tamano = 160.dp)

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = producto.precio.comoPrecio(),
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(text = producto.descripcion)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Materiales / técnica: ${producto.materiales}",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(24.dp))

                val enCarro = itemsCarro.find { it.productoId == producto.id }?.cantidad ?: 0

                Text(text = if (producto.stock > 0) "Stock disponible: ${producto.stock}" else "Agotado")

                Button(
                    onClick = {
                        carroVm.agregar(producto.id)
                        mensaje = "Agregado al carro"
                    },
                    enabled = producto.stock > enCarro,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (producto.stock == 0) "Agotado" else "Agregar al carro")
                }

                if (mensaje.isNotEmpty()) {
                    Text(
                        text = mensaje,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}
