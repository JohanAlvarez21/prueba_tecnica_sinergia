package com.empresa.gestionLogistica.domain.model;

public record Cliente (
        Long idCliente,
        String nombre,
        String apellido,
        String telefono,
        String direccion
){

}
