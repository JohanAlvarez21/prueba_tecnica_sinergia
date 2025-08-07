package com.empresa.gestionLogistica.infrastructure.controller.dto.enviosTerrestresDto;

import java.time.LocalDate;

public record EnvioTerrestreDetalleResponse(
        Long numeroGuia,
        LocalDate fechaRegistro,
        LocalDate fechaEntrega,
        double precioEnvio,
        String placaVehiculo,
        int cantidadProducto,

        Long cliente,
        String nombreCliente,

        Long producto,
        String nombreProducto,
        String tipoProducto,

        Long bodega,
        String nombreBodega
) {
}
