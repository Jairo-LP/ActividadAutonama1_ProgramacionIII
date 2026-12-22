package com.istqmet.libreria;

public record AutorResponse(
        Long id,
        String nombre,
        String apellido,
        String nacionalidad,
        Long perfilId,
        int totalLibros
) {
    public static AutorResponse desdeEntidad(Autor a) {
        return new AutorResponse(
                a.getId(),
                a.getNombre(),
                a.getApellido(),
                a.getNacionalidad(),
                a.getPerfil() != null ? a.getPerfil().getId() : null,
                a.getLibros() != null ? a.getLibros().size() : 0
        );
    }
}
