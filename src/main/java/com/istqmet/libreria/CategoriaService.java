package com.itsqmet.libreria;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaResponse> listarTodas() {
        return categoriaRepository.findAll().stream()
                .map(CategoriaResponse::desdeEntidad)
                .toList();
    }

    public CategoriaResponse buscarPorId(Long id) {
        Categoria cat = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoria " + id + " no encontrada"));
        return CategoriaResponse.desdeEntidad(cat);
    }

    @Transactional
    public CategoriaResponse crear(CategoriaRequest request) {
        String nombre = request.nombre().trim();
        if (categoriaRepository.existsByNombreIgnoreCase(nombre)) {
            throw new ConflictoNegocioException("Ya existe una categoria con el nombre '" + nombre + "'");
        }
        Categoria cat = new Categoria(nombre, request.descripcion());
        return CategoriaResponse.desdeEntidad(categoriaRepository.save(cat));
    }

    @Transactional
    public CategoriaResponse actualizar(Long id, CategoriaRequest request) {
        Categoria existente = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoria " + id + " no encontrada"));
        String nombre = request.nombre().trim();
        if (!existente.getNombre().equalsIgnoreCase(nombre) && categoriaRepository.existsByNombreIgnoreCase(nombre)) {
            throw new ConflictoNegocioException("Ya existe una categoria con el nombre '" + nombre + "'");
        }
        existente.setNombre(nombre);
        existente.setDescripcion(request.descripcion());
        return CategoriaResponse.desdeEntidad(categoriaRepository.save(existente));
    }

    @Transactional
    public void eliminar(Long id) {
        Categoria existente = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoria " + id + " no encontrada"));
        for (Libro libro : existente.getLibros()) {
            libro.getCategorias().remove(existente);
        }
        categoriaRepository.delete(existente);
    }
}
