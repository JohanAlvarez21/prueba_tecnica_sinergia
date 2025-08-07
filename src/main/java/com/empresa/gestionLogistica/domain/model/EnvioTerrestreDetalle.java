package com.empresa.gestionLogistica.domain.model;

import java.time.LocalDate;

public record EnvioTerrestreDetalle(
        Long numeroGuia,
        LocalDate fechaRegistro,
        LocalDate fechaEntrega,
        double precioEnvio,
        String placaVehiculo,
        int cantidadProducto,
        Cliente cliente,
        Producto producto,
        Bodega bodega
){

}
