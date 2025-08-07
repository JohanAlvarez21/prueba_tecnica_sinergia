package com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases;

import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;

public interface ModificarEnvioMaritimoUseCase {
    EnvioMaritimo modificarEnvioMaritimo(Long numeroGuia, EnvioMaritimo envioMaritimo);
}
