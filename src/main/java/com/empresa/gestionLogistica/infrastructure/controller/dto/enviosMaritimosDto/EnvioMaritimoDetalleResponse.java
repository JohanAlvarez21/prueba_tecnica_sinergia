package com.empresa.gestionLogistica.infrastructure.controller.dto.enviosMaritimosDto;

import java.time.LocalDate;

public record EnvioMaritimoDetalleResponse(
        Long numeroGuia,
        LocalDate fechaRegistro,
        LocalDate fechaEntrega,
        double precioEnvio,
        String numeroFlota,
        int cantidadProducto,

        Long cliente,
        String nombreCliente,

        Long producto,
        String nombreProducto,
        String tipoProducto,

        Long puerto,
        String nombrePuerto
) {
}
