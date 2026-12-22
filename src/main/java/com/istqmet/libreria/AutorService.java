package com.itsqmet.libreria;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<AutorResponse> listarTodos() {
        return autorRepository.findAll().stream()
                .map(AutorResponse::desdeEntidad)
                .toList();
    }

    public AutorResponse buscarPorId(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor " + id + " no encontrado"));
        return AutorResponse.desdeEntidad(autor);
    }

    @Transactional
    public AutorResponse crear(AutorRequest request) {
        Autor autor = new Autor(
                request.nombre().trim(),
                request.apellido().trim(),
                request.nacionalidad() != null ? request.nacionalidad().trim() : null
        );
        return AutorResponse.desdeEntidad(autorRepository.save(autor));
    }

    @Transactional
    public AutorResponse actualizar(Long id, AutorRequest request) {
        Autor existente = autorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor " + id + " no encontrado"));
        existente.setNombre(request.nombre().trim());
        existente.setApellido(request.apellido().trim());
        existente.setNacionalidad(request.nacionalidad() != null ? request.nacionalidad().trim() : null);
        return AutorResponse.desdeEntidad(autorRepository.save(existente));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Autor " + id + " no encontrado");
        }
        autorRepository.deleteById(id);
    }
}
