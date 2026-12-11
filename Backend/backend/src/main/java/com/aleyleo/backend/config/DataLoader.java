package com.aleyleo.backend.config;

import com.aleyleo.backend.entity.Categoria;
import com.aleyleo.backend.entity.DetallePedido;
import com.aleyleo.backend.entity.EstadoPedido;
import com.aleyleo.backend.entity.Pedido;
import com.aleyleo.backend.entity.Producto;
import com.aleyleo.backend.entity.Usuario;
import com.aleyleo.backend.repository.CategoriaRepository;
import com.aleyleo.backend.repository.PedidoRepository;
import com.aleyleo.backend.repository.ProductoRepository;
import com.aleyleo.backend.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final PedidoRepository pedidoRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UsuarioRepository usuarioRepository,
                      CategoriaRepository categoriaRepository,
                      ProductoRepository productoRepository,
                      PedidoRepository pedidoRepository,
                      PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
        this.pedidoRepository = pedidoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        usuario("Ale", "admin@aleyleo.cl", "admin123", "Taller Ale y Leo", "ADMIN");
        Usuario maria = usuario("María Pérez", "maria@correo.cl", "maria123", "Av. Providencia 1234, Santiago", "CLIENTE");
        usuario("Juan Soto", "juan@correo.cl", "juan123", "Los Alerces 456, Ñuñoa", "CLIENTE");
        usuario("Camila Rojas", "camila@correo.cl", "camila123", "Calle Prat 789, Valparaíso", "CLIENTE");

        if (categoriaRepository.count() > 0) {
            return;
        }

        Categoria ceramica = categoria("Cerámica", "🏺");
        Categoria textiles = categoria("Textiles", "🧶");
        Categoria madera = categoria("Madera", "🪵");
        Categoria joyeria = categoria("Joyería", "💍");

        Producto jarron = producto("Jarrón de greda negra", "Jarrón pulido a mano con acabado brillante.", "Greda, cocción en horno de barro", 15990, 10, "🏺", ceramica);
        producto("Set de 4 tazas pintadas", "Tazas decoradas a mano, una por una.", "Cerámica esmaltada", 12990, 15, "☕", ceramica);
        Producto poncho = producto("Poncho de lana", "Poncho abrigado tejido a mano.", "Lana de oveja, telar", 45990, 5, "🧥", textiles);
        producto("Chal tejido a telar", "Chal liviano en colores tierra.", "Lana e hilo de algodón", 29990, 8, "🧣", textiles);
        producto("Tabla de picoteo", "Tabla para servir, de una sola pieza.", "Madera de raulí", 18990, 12, "🪵", madera);
        producto("Cucharas talladas", "Set de 3 cucharas talladas a mano.", "Madera de lingue", 6990, 20, "🥄", madera);
        producto("Collar de cobre", "Collar martillado con dije redondo.", "Cobre martillado", 22990, 6, "📿", joyeria);
        producto("Aros de lapislázuli", "Aros con piedra natural azul.", "Plata y lapislázuli", 19990, 0, "💎", joyeria);

        pedido(maria, EstadoPedido.FINALIZADA, LocalDateTime.now().minusDays(5), jarron, 1);
        pedido(maria, EstadoPedido.EN_PREPARACION, LocalDateTime.now().minusDays(1), poncho, 1);
    }

    private Usuario usuario(String nombre, String mail, String password, String direccion, String rol) {
        return usuarioRepository.findByMail(mail).orElseGet(() -> {
            Usuario usuario = new Usuario();
            usuario.setNombre(nombre);
            usuario.setMail(mail);
            usuario.setPassword(passwordEncoder.encode(password));
            usuario.setDireccion(direccion);
            usuario.setRol(rol);
            return usuarioRepository.save(usuario);
        });
    }

    private Categoria categoria(String nombre, String emoji) {
        Categoria categoria = new Categoria();
        categoria.setNombre(nombre);
        categoria.setEmoji(emoji);
        return categoriaRepository.save(categoria);
    }

    private Producto producto(String nombre, String descripcion, String materiales,
                              int precio, int stock, String emoji, Categoria categoria) {
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setMateriales(materiales);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setEmoji(emoji);
        producto.setCategoria(categoria);
        return productoRepository.save(producto);
    }

    private void pedido(Usuario usuario, EstadoPedido estado, LocalDateTime fecha,
                        Producto producto, int cantidad) {
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setFecha(fecha);
        pedido.setDireccion(usuario.getDireccion());
        pedido.setEstado(estado);
        pedido.setTotal(producto.getPrecio() * cantidad);

        DetallePedido detalle = new DetallePedido();
        detalle.setPedido(pedido);
        detalle.setProducto(producto);
        detalle.setCantidad(cantidad);
        detalle.setPrecioUnitario(producto.getPrecio());

        List<DetallePedido> detalles = new ArrayList<>();
        detalles.add(detalle);
        pedido.setDetalles(detalles);

        pedidoRepository.save(pedido);
    }
}
