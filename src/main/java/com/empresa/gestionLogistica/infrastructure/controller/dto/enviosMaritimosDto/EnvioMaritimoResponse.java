package com.empresa.gestionLogistica.infrastructure.controller.dto.enviosMaritimosDto;

import java.time.LocalDate;

public record EnvioMaritimoResponse(
        Long numeroGuia,
        LocalDate fechaRegistro,
        LocalDate fechaEntrega,
        double precioEnvio,
        String numeroFlota,
        int cantidadProducto,
        Long cliente,
        Long producto,
        Long puerto
) {
}
