package com.itsqmet.libreria;

public record CategoriaResponse(
        Long id,
        String nombre,
        String descripcion,
        int totalLibros
) {
    public static CategoriaResponse desdeEntidad(Categoria c) {
        return new CategoriaResponse(
                c.getId(),
                c.getNombre(),
                c.getDescripcion(),
                c.getLibros() != null ? c.getLibros().size() : 0
        );
    }
}
