package com.empresa.gestionLogistica.infrastructure.controller.dto.puertosDto;

import jakarta.validation.constraints.NotBlank;

public record PuertoRequest(
        @NotBlank(message = "El nombre del puerto es obligatorio")
        String nombre,

        @NotBlank(message = "La ubicación del puerto es obligatoria")
        String ubicacion
) {
}
