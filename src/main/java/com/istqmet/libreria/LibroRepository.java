package com.itsqmet.libreria;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    boolean existsByIsbnIgnoreCase(String isbn);
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
}
