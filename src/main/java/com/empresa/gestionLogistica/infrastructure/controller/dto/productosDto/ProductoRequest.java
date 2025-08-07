package com.empresa.gestionLogistica.infrastructure.controller.dto.productosDto;

import jakarta.validation.constraints.NotBlank;

public record ProductoRequest(
        @NotBlank(message = "El nombre del producto es obligatorio")
        String nombre,

        @NotBlank(message = "La descripción del producto es obligatoria")
        String descripcion,

        @NotBlank(message = "El tipo de producto es obligatorio")
        String tipoProducto
) {
}
