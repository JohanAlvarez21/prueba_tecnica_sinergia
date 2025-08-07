package com.empresa.gestionLogistica.infrastructure.controller;

import com.empresa.gestionLogistica.application.port.in.productoUseCases.ListarProductosUseCase;
import com.empresa.gestionLogistica.application.port.in.productoUseCases.RegistrarProductoUseCase;
import com.empresa.gestionLogistica.domain.model.Producto;
import com.empresa.gestionLogistica.infrastructure.controller.dto.productosDto.ProductoRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.productosDto.ProductoResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final RegistrarProductoUseCase registrarProductoUseCase;
    private final ListarProductosUseCase listarProductosUseCase;

    public ProductoController(RegistrarProductoUseCase registrarProductoUseCase, ListarProductosUseCase listarProductosUseCase) {
        this.registrarProductoUseCase = registrarProductoUseCase;
        this.listarProductosUseCase = listarProductosUseCase;
    }

    @PostMapping("/crearProducto")
    public ResponseEntity<ProductoResponse> crearProducto(@Valid @RequestBody ProductoRequest productoRequest) {
        Producto producto = new Producto(
                null,
                productoRequest.nombre(),
                productoRequest.descripcion(),
                productoRequest.tipoProducto()
        );

        Producto productoCreado = registrarProductoUseCase.registrarProducto(producto);

        ProductoResponse response = new ProductoResponse(
                productoCreado.idProducto(),
                productoCreado.nombre(),
                productoCreado.descripcion(),
                productoCreado.tipoProducto(),
                null,
                null
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/listarProductos")
    public ResponseEntity<List<ProductoResponse>> listarProductos() {
        List<ProductoResponse> productos = listarProductosUseCase.listarProductos()
                .stream()
                .map(producto -> new ProductoResponse(
                        producto.idProducto(),
                        producto.nombre(),
                        producto.descripcion(),
                        producto.tipoProducto(),
                        null,
                        null
                ))
                .toList();

        return ResponseEntity.ok(productos);
    }

}
