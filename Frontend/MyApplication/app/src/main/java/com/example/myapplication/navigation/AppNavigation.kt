package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.view.AdminPedidosScreen
import com.example.myapplication.view.AdminStockScreen
import com.example.myapplication.view.CarroScreen
import com.example.myapplication.view.ConfirmacionScreen
import com.example.myapplication.view.DetalleScreen
import com.example.myapplication.view.FavoritosScreen
import com.example.myapplication.view.InicioScreen
import com.example.myapplication.view.LoginScreen
import com.example.myapplication.view.PedidosScreen
import com.example.myapplication.view.ProductosScreen
import com.example.myapplication.view.QrScreen
import com.example.myapplication.view.RegistroScreen
import com.example.myapplication.view.SolicitudScreen
import com.example.myapplication.viewmodel.CarroViewModel
import com.example.myapplication.viewmodel.CatalogoViewModel
import com.example.myapplication.viewmodel.FavoritoViewModel
import com.example.myapplication.viewmodel.PedidoViewModel
import com.example.myapplication.viewmodel.UsuarioViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val usuarioVm: UsuarioViewModel = viewModel()
    val catalogoVm: CatalogoViewModel = viewModel()
    val favoritoVm: FavoritoViewModel = viewModel()
    val carroVm: CarroViewModel = viewModel()
    val pedidoVm: PedidoViewModel = viewModel()

    val irA: (String) -> Unit = { ruta ->
        navController.navigate(ruta) {
            popUpTo(Rutas.INICIO)
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = if (usuarioVm.usuarioActual.value != null) Rutas.INICIO else Rutas.LOGIN

    ) {

        composable(Rutas.LOGIN) {
            LoginScreen(
                usuarioVm = usuarioVm,
                onIrRegistro = { navController.navigate(Rutas.REGISTRO) },
                onLoginOk = {
                    navController.navigate(Rutas.INICIO) {
                        popUpTo(Rutas.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Rutas.REGISTRO) {
            RegistroScreen(
                usuarioVm = usuarioVm,
                onVolver = { navController.popBackStack() },
                onRegistroOk = {
                    navController.navigate(Rutas.INICIO) {
                        popUpTo(Rutas.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Rutas.INICIO) {
            InicioScreen(
                usuarioVm = usuarioVm,
                catalogoVm = catalogoVm,
                onCategoria = { id -> navController.navigate(Rutas.productos(id)) },
                onCerrarSesion = {
                    usuarioVm.cerrarSesion()
                    pedidoVm.limpiar()
                    navController.navigate(Rutas.LOGIN) {
                        popUpTo(Rutas.INICIO) { inclusive = true }
                    }
                },
                onEscanearQR = { navController.navigate(Rutas.QR) },
                onGestionPedidos = { navController.navigate(Rutas.ADMIN_PEDIDOS) },
                onGestionStock = { navController.navigate(Rutas.ADMIN_STOCK) },
                irA = irA
            )
        }

        composable(
            route = Rutas.PRODUCTOS,
            arguments = listOf(navArgument("categoriaId") { type = NavType.IntType })
        ) { entrada ->
            val categoriaId = entrada.arguments?.getInt("categoriaId") ?: 0

            ProductosScreen(
                categoriaId = categoriaId,
                catalogoVm = catalogoVm,
                favoritoVm = favoritoVm,
                onProducto = { id -> navController.navigate(Rutas.detalle(id)) },
                onVolver = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.DETALLE,
            arguments = listOf(navArgument("productoId") { type = NavType.IntType })
        ) { entrada ->
            val productoId = entrada.arguments?.getInt("productoId") ?: 0

            DetalleScreen(
                productoId = productoId,
                catalogoVm = catalogoVm,
                favoritoVm = favoritoVm,
                carroVm = carroVm,
                onVolver = { navController.popBackStack() }
            )
        }

        composable(Rutas.FAVORITOS) {
            FavoritosScreen(
                catalogoVm = catalogoVm,
                favoritoVm = favoritoVm,
                onProducto = { id -> navController.navigate(Rutas.detalle(id)) },
                irA = irA
            )
        }

        composable(Rutas.CARRO) {
            CarroScreen(
                catalogoVm = catalogoVm,
                carroVm = carroVm,
                onContinuar = { navController.navigate(Rutas.SOLICITUD) },
                irA = irA
            )
        }

        composable(Rutas.SOLICITUD) {
            SolicitudScreen(
                usuarioVm = usuarioVm,
                catalogoVm = catalogoVm,
                carroVm = carroVm,
                pedidoVm = pedidoVm,
                onVolver = { navController.popBackStack() },
                onConfirmado = {
                    navController.navigate(Rutas.CONFIRMACION) {
                        popUpTo(Rutas.INICIO)
                    }
                }
            )
        }

        composable(Rutas.CONFIRMACION) {
            ConfirmacionScreen(
                onVerPedidos = {
                    navController.navigate(Rutas.PEDIDOS) {
                        popUpTo(Rutas.INICIO)
                    }
                },
                onSeguirComprando = {
                    navController.navigate(Rutas.INICIO) {
                        popUpTo(Rutas.INICIO) { inclusive = true }
                    }
                }
            )
        }

        composable(Rutas.PEDIDOS) {
            PedidosScreen(
                pedidoVm = pedidoVm,
                irA = irA
            )
        }
        composable(Rutas.QR) {
            QrScreen(onVolver = { navController.popBackStack() })
        }

        composable(Rutas.ADMIN_PEDIDOS) {
            AdminPedidosScreen(pedidoVm, onVolver = { navController.popBackStack() })
        }

        composable(Rutas.ADMIN_STOCK) {
            AdminStockScreen(
                catalogoVm = catalogoVm,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}
