package com.example.myapplication.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.CatalogoViewModel

@Composable
fun AdminStockScreen(
    catalogoVm: CatalogoViewModel,
    onVolver: () -> Unit
) {
    val productos by catalogoVm.productos.collectAsState()

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Titulo("Gestionar stock")

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items = productos, key = { it.id }) { producto ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = producto.nombre,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(text = "Stock actual: ${producto.stock}")

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(
                                    onClick = { catalogoVm.sumarStock(producto.id, -1) }
                                ) { Text("-1") }
                                OutlinedButton(
                                    onClick = { catalogoVm.sumarStock(producto.id, 1) }
                                ) { Text("+1") }
                                OutlinedButton(
                                    onClick = { catalogoVm.sumarStock(producto.id, 10) }
                                ) { Text("+10") }
                            }
                        }
                    }
                }
            }

            OutlinedButton(onClick = onVolver) { Text("Volver") }
        }
    }
}