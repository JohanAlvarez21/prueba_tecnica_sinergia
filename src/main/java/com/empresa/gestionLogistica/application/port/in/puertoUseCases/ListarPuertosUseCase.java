package com.empresa.gestionLogistica.application.port.in.puertoUseCases;

import com.empresa.gestionLogistica.domain.model.Puerto;

import java.util.List;

public interface ListarPuertosUseCase {
    List<Puerto> listarPuertos();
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
