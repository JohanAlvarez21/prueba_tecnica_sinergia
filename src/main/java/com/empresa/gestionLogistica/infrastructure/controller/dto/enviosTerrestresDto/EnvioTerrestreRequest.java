package com.empresa.gestionLogistica.infrastructure.controller.dto.enviosTerrestresDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record EnvioTerrestreRequest(
        @NotNull(message = "La fecha de registro es obligatoria")
        LocalDate fechaRegistro,

        @NotNull(message = "La fecha de entrega es obligatoria")
        LocalDate fechaEntrega,

        @Positive(message = "El precio del envío debe ser mayor que cero")
        double precioEnvio,

        @NotBlank(message = "La placa del vehículo es obligatoria")
        String placaVehiculo,

        @Positive(message = "La cantidad de producto debe ser mayor que cero")
        int cantidadProducto,

        @NotNull(message = "El ID del cliente es obligatorio")
        Long cliente,

        @NotNull(message = "El ID del producto es obligatorio")
        Long producto,

        @NotNull(message = "El ID de la bodega es obligatorio")
        Long bodega
) {
}
