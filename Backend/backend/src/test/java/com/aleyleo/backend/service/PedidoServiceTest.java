package com.aleyleo.backend.service;

import com.aleyleo.backend.dto.ItemPedidoRequest;
import com.aleyleo.backend.dto.PedidoRequest;
import com.aleyleo.backend.dto.PedidoResponse;
import com.aleyleo.backend.entity.Categoria;
import com.aleyleo.backend.entity.EstadoPedido;
import com.aleyleo.backend.entity.Pedido;
import com.aleyleo.backend.entity.Producto;
import com.aleyleo.backend.entity.Usuario;
import com.aleyleo.backend.exception.RecursoNoEncontradoException;
import com.aleyleo.backend.exception.StockInsuficienteException;
import com.aleyleo.backend.repository.PedidoRepository;
import com.aleyleo.backend.repository.ProductoRepository;
import com.aleyleo.backend.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PedidoServiceTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private PedidoService pedidoService;

    private Usuario usuario;
    private Producto jarron;

    @BeforeEach
    void preparar() {
        usuario = new Usuario();
        usuario.setNombre("Ana");
        usuario.setMail("ana@correo.cl");

        Categoria categoria = new Categoria();
        categoria.setNombre("Cerámica");

        jarron = new Producto();
        jarron.setId(1L);
        jarron.setNombre("Jarrón");
        jarron.setPrecio(10000);
        jarron.setStock(5);
        jarron.setCategoria(categoria);
    }

    @Test
    void crearPedidoDescuentaStockYCalculaTotal() {
        when(usuarioRepository.findByMail("ana@correo.cl")).thenReturn(Optional.of(usuario));
        when(productoRepository.findById(1L)).thenReturn(Optional.of(jarron));
        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(i -> i.getArgument(0));

        PedidoResponse respuesta = pedidoService.crear("ana@correo.cl",
                new PedidoRequest("Calle 1", List.of(new ItemPedidoRequest(1L, 2))));

        assertEquals(20000, respuesta.total());
        assertEquals(EstadoPedido.GENERADA, respuesta.estado());
        assertEquals(3, jarron.getStock());
    }

    @Test
    void crearPedidoSinStockFalla() {
        when(usuarioRepository.findByMail("ana@correo.cl")).thenReturn(Optional.of(usuario));
        when(productoRepository.findById(1L)).thenReturn(Optional.of(jarron));

        assertThrows(StockInsuficienteException.class, () -> pedidoService.crear("ana@correo.cl",
                new PedidoRequest("Calle 1", List.of(new ItemPedidoRequest(1L, 9)))));

        verify(pedidoRepository, never()).save(any());
    }

    @Test
    void crearPedidoConProductoInexistenteFalla() {
        when(usuarioRepository.findByMail("ana@correo.cl")).thenReturn(Optional.of(usuario));
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNoEncontradoException.class, () -> pedidoService.crear("ana@correo.cl",
                new PedidoRequest("Calle 1", List.of(new ItemPedidoRequest(99L, 1)))));
    }

    @Test
    void cambiarEstadoActualizaElPedido() {
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setEstado(EstadoPedido.GENERADA);

        when(pedidoRepository.findById(1L)).thenReturn(Optional.of(pedido));
        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(i -> i.getArgument(0));

        PedidoResponse respuesta = pedidoService.cambiarEstado(1L, EstadoPedido.RECIBIDA);

        assertEquals(EstadoPedido.RECIBIDA, respuesta.estado());
    }
}
