package com.example.myapplication.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.navigation.Rutas
import com.example.myapplication.viewmodel.CatalogoViewModel
import com.example.myapplication.viewmodel.UsuarioViewModel

@Composable
fun InicioScreen(
    usuarioVm: UsuarioViewModel,
    catalogoVm: CatalogoViewModel,
    onCategoria: (Int) -> Unit,
    onCerrarSesion: () -> Unit,
    onGestionPedidos: () -> Unit,
    onGestionStock: () -> Unit,
    onEscanearQR: () -> Unit,
    irA: (String) -> Unit
) {
    val usuario by usuarioVm.usuarioActual.collectAsState()
    val categorias by catalogoVm.categorias.collectAsState()
    val error by catalogoVm.error.collectAsState()

    LaunchedEffect(Unit) {
        catalogoVm.cargar()
    }

    Scaffold(
        bottomBar = { BarraInferior(Rutas.INICIO, irA) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Hola, ${usuario?.nombre ?: ""}",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    if (usuario?.rol == "ADMIN") {
                        Text(text = "Propietario", color = MaterialTheme.colorScheme.primary)
                    }
                    Text(text = "¿Qué artesanía buscas hoy?")
                }
                IconButton(onClick = onCerrarSesion) {
                    Icon(
                        Icons.AutoMirrored.Filled.ExitToApp,
                        contentDescription = "Cerrar sesión"
                    )
                }
            }

            Spacer(modifier = Modifier.padding(8.dp))

            Titulo("Categorías")

            Button(onClick = onEscanearQR, modifier = Modifier.fillMaxWidth()) {
                Text("Escanear QR")
            }

            if (usuario?.rol == "ADMIN") {
                Button(
                    onClick = onGestionPedidos,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Gestionar pedidos")
                }
                Button(
                    onClick = onGestionStock,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Gestionar stock")
                }
            }

            error?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error)
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(items = categorias, key = { it.id }) { categoria ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onCategoria(categoria.id) }
                    ) {
                        Row(
                            modifier = Modifier.padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = categoria.emoji, fontSize = 36.sp)
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = categoria.nombre,
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    }
                }
            }
        }
    }
}
