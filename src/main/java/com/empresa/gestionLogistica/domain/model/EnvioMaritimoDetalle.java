package com.empresa.gestionLogistica.domain.model;

import java.time.LocalDate;

public record EnvioMaritimoDetalle(
        Long numeroGuia,
        LocalDate fechaRegistro,
        LocalDate fechaEntrega,
        double precioEnvio,
        String numeroFlota,
        int cantidadProducto,
        Cliente cliente,
        Producto producto,
        Puerto puerto
){

}
