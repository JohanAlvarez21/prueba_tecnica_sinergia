package com.empresa.gestionLogistica.infrastructure.controller.dto.puertosDto;

import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;

import java.util.List;

public record PuertoResponse(
        Long idPuerto,
        String nombre,
        String ubicacion,
        List<EnvioMaritimo> envioMaritimos
) {
}
