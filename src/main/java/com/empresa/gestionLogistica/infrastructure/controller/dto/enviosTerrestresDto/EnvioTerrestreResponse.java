package com.empresa.gestionLogistica.infrastructure.controller.dto.enviosTerrestresDto;

import java.time.LocalDate;

public record EnvioTerrestreResponse(
        Long numeroGuia,
        LocalDate fechaRegistro,
        LocalDate fechaEntrega,
        double precioEnvio,
        String placaVehiculo,
        int cantidadProducto,
        Long cliente,
        Long producto,
        Long bodega
) {
}
