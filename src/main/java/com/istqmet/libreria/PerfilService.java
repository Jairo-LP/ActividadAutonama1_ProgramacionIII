package com.itsqmet.libreria;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class PerfilService {

    private final PerfilRepository perfilRepository;
    private final AutorRepository autorRepository;

    public PerfilService(PerfilRepository perfilRepository, AutorRepository autorRepository) {
        this.perfilRepository = perfilRepository;
        this.autorRepository = autorRepository;
    }

    public List<PerfilResponse> listarTodos() {
        return perfilRepository.findAll().stream()
                .map(PerfilResponse::desdeEntidad)
                .toList();
    }

    public PerfilResponse buscarPorId(Long id) {
        Perfil perfil = perfilRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Perfil " + id + " no encontrado"));
        return PerfilResponse.desdeEntidad(perfil);
    }

    @Transactional
    public PerfilResponse crear(PerfilRequest request) {
        Autor autor = autorRepository.findById(request.autorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor " + request.autorId() + " no encontrado"));
        if (perfilRepository.existsByAutorId(autor.getId())) {
            throw new ConflictoNegocioException("El autor " + autor.getId() + " ya tiene un perfil asignado");
        }
        String correo = request.correo() != null && !request.correo().isBlank() ? request.correo().trim() : null;
        if (correo != null && perfilRepository.existsByCorreoIgnoreCase(correo)) {
            throw new ConflictoNegocioException("Ya existe un perfil con el correo '" + correo + "'");
        }
        Perfil perfil = new Perfil(request.biografia(), correo, request.sitioWeb(), autor);
        return PerfilResponse.desdeEntidad(perfilRepository.save(perfil));
    }

    @Transactional
    public PerfilResponse actualizar(Long id, PerfilRequest request) {
        Perfil existente = perfilRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Perfil " + id + " no encontrado"));
        Autor autor = autorRepository.findById(request.autorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor " + request.autorId() + " no encontrado"));
        if (!existente.getAutor().getId().equals(autor.getId()) && perfilRepository.existsByAutorId(autor.getId())) {
            throw new ConflictoNegocioException("El autor " + autor.getId() + " ya tiene un perfil asignado");
        }
        String correo = request.correo() != null && !request.correo().isBlank() ? request.correo().trim() : null;
        if (correo != null && !correo.equalsIgnoreCase(existente.getCorreo())
                && perfilRepository.existsByCorreoIgnoreCase(correo)) {
            throw new ConflictoNegocioException("Ya existe un perfil con el correo '" + correo + "'");
        }
        existente.setBiografia(request.biografia());
        existente.setCorreo(correo);
        existente.setSitioWeb(request.sitioWeb());
        existente.setAutor(autor);
        return PerfilResponse.desdeEntidad(perfilRepository.save(existente));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!perfilRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Perfil " + id + " no encontrado");
        }
        perfilRepository.deleteById(id);
    }
}
