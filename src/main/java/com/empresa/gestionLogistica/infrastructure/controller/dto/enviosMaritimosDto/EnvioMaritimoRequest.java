package com.empresa.gestionLogistica.infrastructure.controller.dto.enviosMaritimosDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EnvioMaritimoRequest(
        @NotNull(message = "La fecha de registro es obligatoria")
        LocalDate fechaRegistro,

        @NotNull(message = "La fecha de entrega es obligatoria")
        LocalDate fechaEntrega,

        @NotNull(message = "El precio del envío es obligatorio")
        Double precioEnvio,

        @NotBlank(message = "El número de flota es obligatorio")
        String numeroFlota,

        @NotNull(message = "La cantidad del producto es obligatoria")
        Integer cantidadProducto,

        @NotNull(message = "El cliente es obligatorio")
        Long cliente,

        @NotNull(message = "El producto es obligatorio")
        Long producto,

        @NotNull(message = "El puerto es obligatorio")
        Long puerto
) {
}
