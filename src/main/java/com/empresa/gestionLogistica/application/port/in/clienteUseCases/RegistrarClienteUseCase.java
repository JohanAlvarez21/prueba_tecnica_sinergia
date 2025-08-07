package com.empresa.gestionLogistica.application.port.in.clienteUseCases;

import com.empresa.gestionLogistica.domain.model.Cliente;

public interface RegistrarClienteUseCase {
    Cliente registrarCliente(Cliente cliente);
}

//Orden para crear cosas en hexagonal
/*
* dominio/model
* infraestructura/persistance/Entity
* application/port/in/Casos de uso
* application/service
*
*
*
*
*
*
*
*
* */
