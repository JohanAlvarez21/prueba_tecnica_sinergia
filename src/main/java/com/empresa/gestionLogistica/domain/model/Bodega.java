package com.empresa.gestionLogistica.domain.model;

import java.util.List;

public record Bodega(
        Long idBodega,
        String nombre,
        String ubicacion
) {
}
