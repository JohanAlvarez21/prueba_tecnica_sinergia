package com.empresa.gestionLogistica.infrastructure.controller.dto.productosDto;

import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;

import java.util.List;

public record ProductoResponse(
        Long idProducto,
        String nombre,
        String descripcion,
        String tipoProducto,
        List<EnvioTerrestre> enviosTerrestres,
        List<EnvioMaritimo> enviosMaritimos
) {
}
