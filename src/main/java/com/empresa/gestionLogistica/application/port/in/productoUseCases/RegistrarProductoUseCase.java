package com.empresa.gestionLogistica.application.port.in.productoUseCases;

import com.empresa.gestionLogistica.domain.model.Producto;

public interface RegistrarProductoUseCase {
    Producto registrarProducto(Producto producto);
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
