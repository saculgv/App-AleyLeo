package com.example.myapplication.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Producto
import com.example.myapplication.navigation.Rutas
import java.util.Locale

fun Int.comoPrecio(): String {
    return "$" + String.format(Locale.US, "%,d", this).replace(',', '.')
}

@Composable
fun Titulo(texto: String) {
    Text(
        text = texto,
        style = MaterialTheme.typography.headlineSmall,
        modifier = Modifier.padding(bottom = 12.dp)
    )
}

@Composable
fun ImagenProducto(emoji: String, tamano: Dp = 72.dp) {
    Box(
        modifier = Modifier
            .size(tamano)
            .background(
                MaterialTheme.colorScheme.secondaryContainer,
                RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(text = emoji, fontSize = (tamano.value / 2).sp)
    }
}

@Composable
fun BarraInferior(rutaActual: String, irA: (String) -> Unit) {
    NavigationBar {
        NavigationBarItem(
            selected = rutaActual == Rutas.INICIO,
            onClick = { irA(Rutas.INICIO) },
            icon = { Icon(Icons.Filled.Home, contentDescription = null) },
            label = { Text("Inicio") }
        )
        NavigationBarItem(
            selected = rutaActual == Rutas.FAVORITOS,
            onClick = { irA(Rutas.FAVORITOS) },
            icon = { Icon(Icons.Filled.Favorite, contentDescription = null) },
            label = { Text("Favoritos") }
        )
        NavigationBarItem(
            selected = rutaActual == Rutas.CARRO,
            onClick = { irA(Rutas.CARRO) },
            icon = { Icon(Icons.Filled.ShoppingCart, contentDescription = null) },
            label = { Text("Carro") }
        )
        NavigationBarItem(
            selected = rutaActual == Rutas.PEDIDOS,
            onClick = { irA(Rutas.PEDIDOS) },
            icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
            label = { Text("Pedidos") }
        )
    }
}

@Composable
fun TarjetaProducto(
    producto: Producto,
    esFavorito: Boolean,
    onClick: () -> Unit,
    onFavorito: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ImagenProducto(producto.emoji)

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(text = producto.precio.comoPrecio())
                Text(text = if (producto.stock > 0) "Stock: ${producto.stock}" else "Agotado")
            }

            IconButton(onClick = onFavorito) {
                Icon(
                    imageVector = if (esFavorito) Icons.Filled.Favorite
                    else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorito"
                )
            }
        }
    }
}
