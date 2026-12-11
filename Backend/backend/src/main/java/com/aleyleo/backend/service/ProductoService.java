package com.aleyleo.backend.service;

import com.aleyleo.backend.dto.ProductoRequest;
import com.aleyleo.backend.entity.Categoria;
import com.aleyleo.backend.entity.Producto;
import com.aleyleo.backend.exception.RecursoNoEncontradoException;
import com.aleyleo.backend.repository.CategoriaRepository;
import com.aleyleo.backend.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository,
                           CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<Producto> listar(Long categoriaId) {
        if (categoriaId != null) {
            return productoRepository.findByCategoriaId(categoriaId);
        }
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Producto obtener(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));
    }

    @Transactional
    public Producto crear(ProductoRequest request) {
        Producto producto = new Producto();
        copiarDatos(producto, request);
        return productoRepository.save(producto);
    }

    @Transactional
    public Producto actualizar(Long id, ProductoRequest request) {
        Producto producto = obtener(id);
        copiarDatos(producto, request);
        return productoRepository.save(producto);
    }

    @Transactional
    public Producto ajustarStock(Long id, Integer cantidad) {
        Producto producto = obtener(id);
        producto.setStock(Math.max(0, producto.getStock() + cantidad));
        return productoRepository.save(producto);
    }

    @Transactional
    public void eliminar(Long id) {
        Producto producto = obtener(id);
        productoRepository.delete(producto);
        productoRepository.flush();
    }

    private void copiarDatos(Producto producto, ProductoRequest request) {
        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada"));

        producto.setNombre(request.nombre().trim());
        producto.setDescripcion(request.descripcion());
        producto.setMateriales(request.materiales());
        producto.setPrecio(request.precio());
        producto.setStock(request.stock());
        producto.setEmoji(request.emoji());
        producto.setCategoria(categoria);
    }
}
