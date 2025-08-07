package com.empresa.gestionLogistica.domain.model;

import java.time.LocalDate;

public record EnvioMaritimo (
        Long numeroGuia,
        LocalDate fechaRegistro,
        LocalDate fechaEntrega,
        double precioEnvio,
        String numeroFlota,
        int cantidadProducto,
        Long cliente,
        Long producto,
        Long puerto
){

}
