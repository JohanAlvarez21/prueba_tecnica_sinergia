package com.empresa.gestionLogistica.application.port.in.productoUseCases;

import com.empresa.gestionLogistica.domain.model.Producto;

import java.util.List;

public interface ListarProductosUseCase {
    List<Producto> listarProductos();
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
* */
