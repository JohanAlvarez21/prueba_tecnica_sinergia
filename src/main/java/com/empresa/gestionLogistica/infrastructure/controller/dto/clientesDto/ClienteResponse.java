package com.empresa.gestionLogistica.infrastructure.controller.dto.clientesDto;

import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;

import java.util.List;

public record ClienteResponse(
        Long idCliente,
        String nombre,
        String apellido,
        String telefono,
        String direccion,
        List<EnvioTerrestre> enviosTerrestres,
        List<EnvioMaritimo> enviosMaritimos
) {
}
