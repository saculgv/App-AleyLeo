package com.example.myapplication.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.Card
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
import com.example.myapplication.navigation.Rutas
import com.example.myapplication.viewmodel.CarroViewModel
import com.example.myapplication.viewmodel.CatalogoViewModel

@Composable
fun CarroScreen(
    catalogoVm: CatalogoViewModel,
    carroVm: CarroViewModel,
    onContinuar: () -> Unit,
    irA: (String) -> Unit
) {
    val items by carroVm.items.collectAsState()

    val todos by catalogoVm.productos.collectAsState()

    val lineas = items.mapNotNull { item ->
        todos.find { it.id == item.productoId }?.let { producto -> item to producto }
    }

    val total = lineas.sumOf { (item, producto) -> item.cantidad * producto.precio }

    Scaffold(
        bottomBar = { BarraInferior(Rutas.CARRO, irA) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Titulo("Mi carro")

            if (lineas.isEmpty()) {
                Text("Tu carro está vacío.")
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items = lineas, key = { it.first.productoId }) { (item, producto) ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            ImagenProducto(emoji = producto.emoji, tamano = 56.dp)

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = producto.nombre,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(text = producto.precio.comoPrecio())

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(onClick = { carroVm.cambiarCantidad(item, -1) }) {
                                        Icon(Icons.Filled.Remove, contentDescription = "Menos")
                                    }
                                    Text(text = item.cantidad.toString())
                                    IconButton(
                                        onClick = { carroVm.cambiarCantidad(item, 1) },
                                        enabled = item.cantidad < producto.stock
                                    ) {
                                        Icon(Icons.Filled.Add, contentDescription = "Más")
                                    }
                                }
                            }

                            IconButton(onClick = { carroVm.quitar(item) }) {
                                Icon(Icons.Filled.Delete, contentDescription = "Eliminar")
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Total: ${total.comoPrecio()}",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onContinuar,
                enabled = lineas.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Continuar con la solicitud")
            }
        }
    }
}
