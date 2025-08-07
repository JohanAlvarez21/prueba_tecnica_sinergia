package com.empresa.gestionLogistica;

import com.empresa.gestionLogistica.application.port.in.bodegaUseCases.ListarBodegasUseCase;
import com.empresa.gestionLogistica.application.port.in.bodegaUseCases.RegistrarBodegaUseCase;
import com.empresa.gestionLogistica.domain.model.Bodega;
import com.empresa.gestionLogistica.infrastructure.controller.BodegaController;
import com.empresa.gestionLogistica.infrastructure.controller.dto.bodegasDto.BodegaRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.bodegasDto.BodegaResponse;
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
class BodegaControllerTest {

    @Mock
    private RegistrarBodegaUseCase registrarBodegaUseCase;

    @Mock
    private ListarBodegasUseCase listarBodegasUseCase;

    @InjectMocks
    private BodegaController bodegaController;

    @Test
    void crearBodega_retornarCreated_BodegaResponse() {
        // Given
        BodegaRequest request = new BodegaRequest("Bodega Central", "Medellín");
        Bodega bodegaCreada = new Bodega(1L, "Bodega Central", "Medellín");

        when(registrarBodegaUseCase.registrarBodega(any(Bodega.class))).thenReturn(bodegaCreada);

        // When
        ResponseEntity<BodegaResponse> response = bodegaController.crearBodega(request);

        // Then
        assertEquals(201, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("Bodega Central", response.getBody().nombre());
        verify(registrarBodegaUseCase).registrarBodega(any(Bodega.class));
    }

    @Test
    void listarBodegas_retornaOk_ListaDeBodegas() {
        // Given
        Bodega b1 = new Bodega(1L, "Bodega Norte", "Bogotá");
        Bodega b2 = new Bodega(2L, "Bodega Sur", "Cali");

        when(listarBodegasUseCase.listarBodegas()).thenReturn(List.of(b1, b2));

        // When
        ResponseEntity<List<BodegaResponse>> response = bodegaController.listarBodegas();

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("Bodega Norte", response.getBody().get(0).nombre());
        verify(listarBodegasUseCase).listarBodegas();
    }

    @Test
    void crearBodega_lanzaExcepcion_siUseCaseFalla() {
        // Given
        BodegaRequest request = new BodegaRequest("Bodega Central", "Medellín");
        when(registrarBodegaUseCase.registrarBodega(any())).thenThrow(new RuntimeException("Error al crear bodega"));

        // When / Then
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            bodegaController.crearBodega(request);
        });

        assertEquals("Error al crear bodega", ex.getMessage());
        verify(registrarBodegaUseCase).registrarBodega(any());
    }

    @Test
    void listarBodegas_lanzaExcepcion_siUseCaseFalla() {
        // Given
        when(listarBodegasUseCase.listarBodegas()).thenThrow(new RuntimeException("Fallo al listar bodegas"));

        // When / Then
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            bodegaController.listarBodegas();
        });

        assertEquals("Fallo al listar bodegas", ex.getMessage());
        verify(listarBodegasUseCase).listarBodegas();
    }
}