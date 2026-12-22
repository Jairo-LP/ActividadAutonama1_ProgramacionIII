package com.itsqmet.libreria;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/api/status")
    public Map<String, String> estado() {
        return Map.of(
                "aplicacion", "libreria",
                "estado", "activo",
                "apiAutores", "/api/autores",
                "apiPerfiles", "/api/perfiles",
                "apiLibros", "/api/libros",
                "apiCategorias", "/api/categorias"
        );
    }
}
