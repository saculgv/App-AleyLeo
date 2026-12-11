package com.aleyleo.backend.service;

import com.aleyleo.backend.dto.CategoriaRequest;
import com.aleyleo.backend.entity.Categoria;
import com.aleyleo.backend.exception.RecursoNoEncontradoException;
import com.aleyleo.backend.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Categoria obtener(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada"));
    }

    @Transactional
    public Categoria crear(CategoriaRequest request) {
        Categoria categoria = new Categoria();
        categoria.setNombre(request.nombre().trim());
        categoria.setEmoji(request.emoji());
        return categoriaRepository.save(categoria);
    }

    @Transactional
    public Categoria actualizar(Long id, CategoriaRequest request) {
        Categoria categoria = obtener(id);
        categoria.setNombre(request.nombre().trim());
        categoria.setEmoji(request.emoji());
        return categoriaRepository.save(categoria);
    }

    @Transactional
    public void eliminar(Long id) {
        Categoria categoria = obtener(id);
        categoriaRepository.delete(categoria);
        categoriaRepository.flush();
    }
}
