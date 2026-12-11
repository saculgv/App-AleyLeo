package com.example.myapplication.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.PedidoViewModel

@Composable
fun AdminPedidosScreen(pedidoVm: PedidoViewModel, onVolver: () -> Unit) {
    val pedidos by pedidoVm.pedidos.collectAsState()

    LaunchedEffect(Unit) {
        pedidoVm.cargarTodos()
    }
    val estados = listOf("RECIBIDA", "EN PREPARACION", "FINALIZADA")

    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Titulo("Gestionar pedidos")
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items = pedidos, key = { it.id }) { pedido ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                "Pedido #${pedido.id} - ${pedido.estado}",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text("Cliente: ${pedido.cliente}")
                            Text(pedido.resumen)
                            Text("Despacho: ${pedido.direccion}")
                            Text("Total: ${pedido.total.comoPrecio()}")
                            estados.forEach { estado ->
                                OutlinedButton(
                                    onClick = { pedidoVm.cambiarEstado(pedido.id, estado) }
                                ) { Text(estado) }
                            }
                        }
                    }
                }
            }
            OutlinedButton(onClick = onVolver) { Text("Volver") }
        }
    }
}