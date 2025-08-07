package com.empresa.gestionLogistica.application.port.out;

import com.empresa.gestionLogistica.domain.model.Cliente;
import com.empresa.gestionLogistica.domain.model.Producto;

import java.util.List;

public interface ProductoRepositoryOutPort {
    Producto save(Producto producto);
    List<Producto> listarProductos();
}
