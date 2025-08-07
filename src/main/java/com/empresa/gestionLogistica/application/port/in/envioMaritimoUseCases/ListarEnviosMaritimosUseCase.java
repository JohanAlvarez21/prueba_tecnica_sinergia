package com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases;

import com.empresa.gestionLogistica.domain.model.EnvioMaritimoDetalle;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestreDetalle;

import java.util.List;

public interface ListarEnviosMaritimosUseCase {
    List<EnvioMaritimoDetalle> listarEnviosMaritimos();
}

//Orden para crear cosas en hexagonal
/*
* Model
* Entity
* IUseCase
* Service - implement UseCases - Intancia RepositoryOutPort
* IRepositoryOutPort
* JpaRepositoryAdapter - implement IRepositoryOutPort
*
*
*
*
*
*
*
*
*
* */
