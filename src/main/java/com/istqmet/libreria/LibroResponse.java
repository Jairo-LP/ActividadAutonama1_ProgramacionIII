package com.itsqmet.libreria;

import java.util.List;

public record LibroResponse(
        Long id,
        String titulo,
        String isbn,
        Double precio,
        Integer anioPublicacion,
        Long autorId,
        String autorNombreCompleto,
        List<Long> categoriaIds,
        List<String> categoriaNombres
) {
    public static LibroResponse desdeEntidad(Libro l) {
        String autorNombre = (l.getAutor() != null)
                ? l.getAutor().getNombre() + " " + l.getAutor().getApellido()
                : "";
        List<Long> catIds = l.getCategorias().stream()
                .map(Categoria::getId)
                .sorted()
                .toList();
        List<String> catNombres = l.getCategorias().stream()
                .map(Categoria::getNombre)
                .sorted()
                .toList();
        return new LibroResponse(
                l.getId(),
                l.getTitulo(),
                l.getIsbn(),
                l.getPrecio(),
                l.getAnioPublicacion(),
                l.getAutor() != null ? l.getAutor().getId() : null,
                autorNombre,
                catIds,
                catNombres
        );
    }
}
