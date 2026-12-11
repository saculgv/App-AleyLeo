package com.aleyleo.backend.service;

import com.aleyleo.backend.entity.Producto;
import com.aleyleo.backend.exception.RecursoNoEncontradoException;
import com.aleyleo.backend.repository.CategoriaRepository;
import com.aleyleo.backend.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private ProductoService productoService;

    @Test
    void ajustarStockSumaUnidades() {
        Producto producto = new Producto();
        producto.setStock(5);

        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        when(productoRepository.save(any(Producto.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(15, productoService.ajustarStock(1L, 10).getStock());
    }

    @Test
    void ajustarStockNoBajaDeCero() {
        Producto producto = new Producto();
        producto.setStock(1);

        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        when(productoRepository.save(any(Producto.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(0, productoService.ajustarStock(1L, -5).getStock());
    }

    @Test
    void obtenerProductoInexistenteFalla() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNoEncontradoException.class, () -> productoService.obtener(99L));
    }
}
