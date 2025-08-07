package com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases;

import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestreDetalle;

import java.util.List;

public interface ListarEnviosTerrestresUseCase {
    List<EnvioTerrestreDetalle> listarEnviosTerrestres();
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
