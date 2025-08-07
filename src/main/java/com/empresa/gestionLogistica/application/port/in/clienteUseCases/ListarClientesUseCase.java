package com.empresa.gestionLogistica.application.port.in.clienteUseCases;

import com.empresa.gestionLogistica.domain.model.Cliente;

import java.util.List;

public interface ListarClientesUseCase {
    List<Cliente> listarClientes();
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
