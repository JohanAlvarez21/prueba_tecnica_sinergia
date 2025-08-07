package com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases;

import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;

public interface EliminarEnvioMaritimoUseCase {
    EnvioMaritimo eliminarEnvioMaritimo(Long numeroGuia);
}
