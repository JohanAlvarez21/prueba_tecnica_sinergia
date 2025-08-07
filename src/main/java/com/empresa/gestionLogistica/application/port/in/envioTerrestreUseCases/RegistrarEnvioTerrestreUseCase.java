package com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases;

import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;

public interface RegistrarEnvioTerrestreUseCase {
    EnvioTerrestre registrarEnvioTerrestre(EnvioTerrestre envioTerrestre);
}