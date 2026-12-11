package com.example.myapplication.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myapplication.viewmodel.CarroViewModel
import com.example.myapplication.viewmodel.CatalogoViewModel
import com.example.myapplication.viewmodel.PedidoViewModel
import com.example.myapplication.viewmodel.UsuarioViewModel

@Composable
fun SolicitudScreen(
    usuarioVm: UsuarioViewModel,
    catalogoVm: CatalogoViewModel,
    carroVm: CarroViewModel,
    pedidoVm: PedidoViewModel,
    onVolver: () -> Unit,
    onConfirmado: () -> Unit
) {
    val usuario by usuarioVm.usuarioActual.collectAsState()
    val items by carroVm.items.collectAsState()

    val todos by catalogoVm.productos.collectAsState()
    val errorServidor by pedidoVm.error.collectAsState()

    val lineas = items.mapNotNull { item ->
        todos.find { it.id == item.productoId }?.let { producto -> item to producto }
    }
    val total = lineas.sumOf { (item, producto) -> item.cantidad * producto.precio }

    var nombre by remember { mutableStateOf(usuario?.nombre ?: "") }
    var direccion by remember { mutableStateOf(usuario?.direccion ?: "") }

    var tarjeta by remember { mutableStateOf("") }
    var vencimiento by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }
    var aviso by remember { mutableStateOf("") }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onVolver) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
                Text(
                    text = "Solicitud de compra",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Total a pagar: ${total.comoPrecio()}",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text("Datos de despacho", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text("Pago (simulado)", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = tarjeta,
                onValueChange = { tarjeta = it },
                label = { Text("Número de tarjeta (16 dígitos)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = vencimiento,
                    onValueChange = { vencimiento = it },
                    label = { Text("Vence (MM/AA)") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedTextField(
                    value = cvv,
                    onValueChange = { cvv = it },
                    label = { Text("CVV") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }

            if (aviso.isNotEmpty()) {
                Text(
                    text = aviso,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            errorServidor?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (nombre.isBlank() || direccion.isBlank()) {
                        aviso = "Completa nombre y dirección"
                    } else if (tarjeta.length != 16 || !tarjeta.all { it.isDigit() }) {
                        aviso = "La tarjeta debe tener 16 dígitos"
                    } else if (vencimiento.isBlank()) {
                        aviso = "Ingresa la fecha de vencimiento"
                    } else if (cvv.length != 3 || !cvv.all { it.isDigit() }) {
                        aviso = "El CVV debe tener 3 dígitos"
                    } else if (lineas.any { (item, producto) -> item.cantidad > producto.stock }) {
                        aviso = "Hay productos sin stock suficiente. Revisa tu carro."
                    } else {
                        aviso = ""

                        pedidoVm.generar(direccion.trim(), items) {
                            catalogoVm.cargar()
                            carroVm.vaciar()
                            onConfirmado()
                        }
                    }
                },
                enabled = lineas.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Confirmar solicitud")
            }
        }
    }
}
