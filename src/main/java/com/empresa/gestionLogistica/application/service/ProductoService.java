package com.empresa.gestionLogistica.application.service;

import com.empresa.gestionLogistica.application.port.in.productoUseCases.ListarProductosUseCase;
import com.empresa.gestionLogistica.application.port.in.productoUseCases.RegistrarProductoUseCase;
import com.empresa.gestionLogistica.application.port.out.ProductoRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.Producto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements RegistrarProductoUseCase, ListarProductosUseCase {

    private final ProductoRepositoryOutPort productoRepositoryOutPort;

    public ProductoService(ProductoRepositoryOutPort productoRepositoryOutPort) {
        this.productoRepositoryOutPort = productoRepositoryOutPort;
    }

    @Override
    public Producto registrarProducto(Producto producto) {
        return productoRepositoryOutPort.save(producto);
    }

    @Override
    public List<Producto> listarProductos() {
        return productoRepositoryOutPort.listarProductos();
    }


//    @Override
//    public Optional<Usuario> findUsuarioById(Long id) {
//
//        return usuarioRepositorioOutPort.findUsuarioById(id);
//    }
}
