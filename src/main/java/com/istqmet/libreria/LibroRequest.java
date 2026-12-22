package com.itsqmet.libreria;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.List;

public record LibroRequest(
        @NotBlank(message = "El titulo es obligatorio")
        @Size(max = 150, message = "El titulo no debe superar los 150 caracteres")
        String titulo,

        @NotBlank(message = "El ISBN es obligatorio")
        @Size(max = 30, message = "El ISBN no debe superar los 30 caracteres")
        String isbn,

        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser mayor a 0")
        Double precio,

        Integer anioPublicacion,

        @NotNull(message = "El autorId es obligatorio")
        Long autorId,

        List<Long> categoriaIds
) {}
