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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.navigation.Rutas
import com.example.myapplication.viewmodel.PedidoViewModel

@Composable
fun PedidosScreen(
    pedidoVm: PedidoViewModel,
    irA: (String) -> Unit
) {
    val pedidos by pedidoVm.pedidos.collectAsState()
    val error by pedidoVm.error.collectAsState()

    LaunchedEffect(Unit) {
        pedidoVm.cargarMios()
    }

    Scaffold(
        bottomBar = { BarraInferior(Rutas.PEDIDOS, irA) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Titulo("Mis pedidos")

            error?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error)
            }

            if (pedidos.isEmpty()) {
                Text("Aún no has generado pedidos.")
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(items = pedidos, key = { it.id }) { pedido ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Pedido #${pedido.id}",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = pedido.estado,
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.titleSmall
                                )
                            }
                            Text(text = pedido.fecha)
                            Text(
                                text = pedido.resumen,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                            Text(text = "Despacho: ${pedido.direccion}")
                            Text(
                                text = "Total: ${pedido.total.comoPrecio()}",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            }
        }
    }
}
