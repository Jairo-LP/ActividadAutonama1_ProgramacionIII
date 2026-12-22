package com.itsqmet.libreria;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PerfilRepository extends JpaRepository<Perfil, Long> {
    boolean existsByAutorId(Long autorId);
    boolean existsByCorreoIgnoreCase(String correo);
}
