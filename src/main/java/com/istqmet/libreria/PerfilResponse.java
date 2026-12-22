package com.itsqmet.libreria;

public record PerfilResponse(
        Long id,
        String biografia,
        String correo,
        String sitioWeb,
        Long autorId,
        String autorNombreCompleto
) {
    public static PerfilResponse desdeEntidad(Perfil p) {
        String autorNombre = (p.getAutor() != null)
                ? p.getAutor().getNombre() + " " + p.getAutor().getApellido()
                : "";
        return new PerfilResponse(
                p.getId(),
                p.getBiografia(),
                p.getCorreo(),
                p.getSitioWeb(),
                p.getAutor() != null ? p.getAutor().getId() : null,
                autorNombre
        );
    }
}
