package com.itsqmet.libreria;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    public LibroService(LibroRepository libroRepository,
                        AutorRepository autorRepository,
                        CategoriaRepository categoriaRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<LibroResponse> listarTodos() {
        return libroRepository.findAll().stream()
                .map(LibroResponse::desdeEntidad)
                .toList();
    }

    public LibroResponse buscarPorId(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro " + id + " no encontrado"));
        return LibroResponse.desdeEntidad(libro);
    }

    @Transactional
    public LibroResponse crear(LibroRequest request) {
        String isbn = request.isbn().trim();
        if (libroRepository.existsByIsbnIgnoreCase(isbn)) {
            throw new ConflictoNegocioException("Ya existe un libro con el ISBN '" + isbn + "'");
        }
        Autor autor = autorRepository.findById(request.autorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor " + request.autorId() + " no encontrado"));

        Libro libro = new Libro(request.titulo().trim(), isbn, request.precio(), request.anioPublicacion(), autor);
        libro.setCategorias(resolverCategorias(request.categoriaIds()));
        return LibroResponse.desdeEntidad(libroRepository.save(libro));
    }

    @Transactional
    public LibroResponse actualizar(Long id, LibroRequest request) {
        Libro existente = libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro " + id + " no encontrado"));
        String isbn = request.isbn().trim();
        if (!existente.getIsbn().equalsIgnoreCase(isbn) && libroRepository.existsByIsbnIgnoreCase(isbn)) {
            throw new ConflictoNegocioException("Ya existe un libro con el ISBN '" + isbn + "'");
        }
        Autor autor = autorRepository.findById(request.autorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor " + request.autorId() + " no encontrado"));

        existente.setTitulo(request.titulo().trim());
        existente.setIsbn(isbn);
        existente.setPrecio(request.precio());
        existente.setAnioPublicacion(request.anioPublicacion());
        existente.setAutor(autor);
        existente.setCategorias(resolverCategorias(request.categoriaIds()));
        return LibroResponse.desdeEntidad(libroRepository.save(existente));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Libro " + id + " no encontrado");
        }
        libroRepository.deleteById(id);
    }

    private Set<Categoria> resolverCategorias(List<Long> ids) {
        Set<Categoria> categorias = new HashSet<>();
        if (ids != null) {
            for (Long catId : ids) {
                Categoria cat = categoriaRepository.findById(catId)
                        .orElseThrow(() -> new RecursoNoEncontradoException("Categoria " + catId + " no encontrada"));
                categorias.add(cat);
            }
        }
        return categorias;
    }
}
