package com.empresa.gestionLogistica.application.port.in.bodegaUseCases;

import com.empresa.gestionLogistica.domain.model.Bodega;

import java.util.List;

public interface ListarBodegasUseCase {
    List<Bodega> listarBodegas();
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
