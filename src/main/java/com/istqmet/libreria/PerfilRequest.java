package com.itsqmet.libreria;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PerfilRequest(
        @Size(max = 500, message = "La biografia no debe superar los 500 caracteres")
        String biografia,

        @Email(message = "El correo debe tener un formato valido")
        @Size(max = 120, message = "El correo no debe superar los 120 caracteres")
        String correo,

        @Size(max = 150, message = "El sitio web no debe superar los 150 caracteres")
        String sitioWeb,

        @NotNull(message = "El autorId es obligatorio")
        Long autorId
) {}
