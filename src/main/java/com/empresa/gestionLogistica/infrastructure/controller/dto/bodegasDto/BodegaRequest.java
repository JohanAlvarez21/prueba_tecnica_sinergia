package com.empresa.gestionLogistica.infrastructure.controller.dto.bodegasDto;

import jakarta.validation.constraints.NotBlank;

public record BodegaRequest(
        @NotBlank(message = "El nombre de la bodega es obligatorio")
        String nombre,

        @NotBlank(message = "La ubicación de la bodega es obligatoria")
        String ubicacion
) {
}
