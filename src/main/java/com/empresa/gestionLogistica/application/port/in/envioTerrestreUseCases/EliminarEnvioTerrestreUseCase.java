package com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases;

import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;

public interface EliminarEnvioTerrestreUseCase {
    EnvioTerrestre eliminarEnvioTerrestre(Long numeroGuia);
}
