package com.empresa.gestionLogistica.domain.model;

import jakarta.persistence.Column;

public record Producto (
        Long idProducto,
        String nombre,
        String descripcion,
        String tipoProducto
){

}