package com.empresa.gestionLogistica;

import com.empresa.gestionLogistica.application.port.in.productoUseCases.ListarProductosUseCase;
import com.empresa.gestionLogistica.application.port.in.productoUseCases.RegistrarProductoUseCase;
import com.empresa.gestionLogistica.domain.model.Producto;
import com.empresa.gestionLogistica.infrastructure.controller.ProductoController;
import com.empresa.gestionLogistica.infrastructure.controller.dto.productosDto.ProductoRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.productosDto.ProductoResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoControllerTest {

    @Mock
    private RegistrarProductoUseCase registrarProductoUseCase;

    @Mock
    private ListarProductosUseCase listarProductosUseCase;

    @InjectMocks
    private ProductoController productoController;

    @Test
    void crearProducto_retornarCreated_ProductoResponse() {
        // Given
        ProductoRequest request = new ProductoRequest("Mouse", "Mouse inalámbrico", "Electrónico");
        Producto productoCreado = new Producto(1L, "Mouse", "Mouse inalámbrico", "Electrónico");

        when(registrarProductoUseCase.registrarProducto(any(Producto.class))).thenReturn(productoCreado);

        // When
        ResponseEntity<ProductoResponse> response = productoController.crearProducto(request);

        // Then
        assertEquals(201, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("Mouse", response.getBody().nombre());
        verify(registrarProductoUseCase).registrarProducto(any(Producto.class));
    }

    @Test
    void listarProductos_retornaOk_ListaDeProductos() {
        // Given
        Producto p1 = new Producto(1L, "Teclado", "Teclado mecánico", "Electrónico");
        Producto p2 = new Producto(2L, "Monitor", "Monitor 24 pulgadas", "Electrónico");

        when(listarProductosUseCase.listarProductos()).thenReturn(List.of(p1, p2));

        // When
        ResponseEntity<List<ProductoResponse>> response = productoController.listarProductos();

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("Teclado", response.getBody().get(0).nombre());
        verify(listarProductosUseCase).listarProductos();
    }

    @Test
    void crearProducto_lanzaExcepcion_siUseCaseFalla() {
        // Given
        ProductoRequest request = new ProductoRequest("Mouse", "Mouse inalámbrico", "Electrónico");
        when(registrarProductoUseCase.registrarProducto(any())).thenThrow(new RuntimeException("Error al registrar producto"));

        // When / Then
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            productoController.crearProducto(request);
        });

        assertEquals("Error al registrar producto", ex.getMessage());
        verify(registrarProductoUseCase).registrarProducto(any());
    }

    @Test
    void listarProductos_lanzaExcepcion_siUseCaseFalla() {
        // Given
        when(listarProductosUseCase.listarProductos()).thenThrow(new RuntimeException("Fallo al obtener productos"));

        // When / Then
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            productoController.listarProductos();
        });

        assertEquals("Fallo al obtener productos", ex.getMessage());
        verify(listarProductosUseCase).listarProductos();
    }
}