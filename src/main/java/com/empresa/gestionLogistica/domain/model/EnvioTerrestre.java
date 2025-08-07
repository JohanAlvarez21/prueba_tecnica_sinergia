package com.empresa.gestionLogistica.domain.model;

import java.time.LocalDate;


public record EnvioTerrestre (
        Long numeroGuia,
        LocalDate fechaRegistro,
        LocalDate fechaEntrega,
        double precioEnvio,
        String placaVehiculo,
        int cantidadProducto,
        Long cliente,
        Long producto,
        Long bodega
){

}
