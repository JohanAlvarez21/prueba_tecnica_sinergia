package com.empresa.gestionLogistica.infrastructure.controller.dto.bodegasDto;

import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;

import java.util.List;

public record BodegaResponse(
        Long idBodega,
        String nombre,
        String ubicacion,
        List<EnvioTerrestre> enviosTerrestres
) {
}
