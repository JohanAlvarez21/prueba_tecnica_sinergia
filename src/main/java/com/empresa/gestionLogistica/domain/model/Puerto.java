package com.empresa.gestionLogistica.domain.model;

import java.util.List;

public record Puerto(
        Long idPuerto,
        String nombre,
        String ubicacion
) {
}
