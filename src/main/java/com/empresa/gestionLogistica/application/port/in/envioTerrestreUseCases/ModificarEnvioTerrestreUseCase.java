package com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases;

import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;

public interface ModificarEnvioTerrestreUseCase {
    EnvioTerrestre modificarEnvioTerrestre(Long numeroGuia, EnvioTerrestre envioTerrestre);
}
