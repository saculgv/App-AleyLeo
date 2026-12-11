package com.aleyleo.backend.service;

import com.aleyleo.backend.dto.DetalleResponse;
import com.aleyleo.backend.dto.ItemPedidoRequest;
import com.aleyleo.backend.dto.PedidoRequest;
import com.aleyleo.backend.dto.PedidoResponse;
import com.aleyleo.backend.entity.DetallePedido;
import com.aleyleo.backend.entity.EstadoPedido;
import com.aleyleo.backend.entity.Pedido;
import com.aleyleo.backend.entity.Producto;
import com.aleyleo.backend.entity.Usuario;
import com.aleyleo.backend.exception.RecursoNoEncontradoException;
import com.aleyleo.backend.exception.StockInsuficienteException;
import com.aleyleo.backend.repository.PedidoRepository;
import com.aleyleo.backend.repository.ProductoRepository;
import com.aleyleo.backend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProductoRepository productoRepository,
                         UsuarioRepository usuarioRepository) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public PedidoResponse crear(String mail, PedidoRequest request) {
        Usuario usuario = usuarioRepository.findByMail(mail)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setFecha(LocalDateTime.now());
        pedido.setDireccion(request.direccion().trim());
        pedido.setEstado(EstadoPedido.GENERADA);

        int total = 0;

        for (ItemPedidoRequest item : request.items()) {
            Producto producto = productoRepository.findById(item.productoId())
                    .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado: " + item.productoId()));

            if (producto.getStock() < item.cantidad()) {
                throw new StockInsuficienteException("Stock insuficiente para " + producto.getNombre());
            }

            producto.setStock(producto.getStock() - item.cantidad());

            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedido);
            detalle.setProducto(producto);
            detalle.setCantidad(item.cantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            pedido.getDetalles().add(detalle);

            total += producto.getPrecio() * item.cantidad();
        }

        pedido.setTotal(total);

        return aRespuesta(pedidoRepository.save(pedido));
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listarMios(String mail) {
        return pedidoRepository.findByUsuarioMailOrderByIdDesc(mail).stream()
                .map(this::aRespuesta)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listarTodos() {
        return pedidoRepository.findAllByOrderByIdDesc().stream()
                .map(this::aRespuesta)
                .toList();
    }

    @Transactional
    public PedidoResponse cambiarEstado(Long id, EstadoPedido estado) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Pedido no encontrado"));
        pedido.setEstado(estado);
        return aRespuesta(pedidoRepository.save(pedido));
    }

    private PedidoResponse aRespuesta(Pedido pedido) {
        List<DetalleResponse> detalles = pedido.getDetalles().stream()
                .map(d -> new DetalleResponse(
                        d.getProducto().getId(),
                        d.getProducto().getNombre(),
                        d.getCantidad(),
                        d.getPrecioUnitario()))
                .toList();

        return new PedidoResponse(
                pedido.getId(),
                pedido.getFecha(),
                pedido.getTotal(),
                pedido.getDireccion(),
                pedido.getEstado(),
                pedido.getUsuario().getNombre(),
                detalles);
    }
}
