package com.empresa.gestionLogistica;


import com.empresa.gestionLogistica.application.port.in.puertoUseCases.ListarPuertosUseCase;
import com.empresa.gestionLogistica.application.port.in.puertoUseCases.RegistrarPuertoUseCase;
import com.empresa.gestionLogistica.domain.model.Puerto;
import com.empresa.gestionLogistica.infrastructure.controller.PuertoController;
import com.empresa.gestionLogistica.infrastructure.controller.dto.puertosDto.PuertoRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.puertosDto.PuertoResponse;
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
class PuertoControllerTest {

    @Mock
    private RegistrarPuertoUseCase registrarPuertoUseCase;

    @Mock
    private ListarPuertosUseCase listarPuertosUseCase;

    @InjectMocks
    private PuertoController puertoController;

    @Test
    void crearPuerto_retornarCreated_PuertoResponse() {
        // Given
        PuertoRequest request = new PuertoRequest("Puerto Bravo", "Cartagena");
        Puerto puertoCreado = new Puerto(1L, "Puerto Bravo", "Cartagena");

        when(registrarPuertoUseCase.registrarPuerto(any(Puerto.class))).thenReturn(puertoCreado);

        // When
        ResponseEntity<PuertoResponse> response = puertoController.crearPuerto(request);

        // Then
        assertEquals(201, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("Puerto Bravo", response.getBody().nombre());
        verify(registrarPuertoUseCase).registrarPuerto(any(Puerto.class));
    }

    @Test
    void listarPuertos_retornaOk_ListaDePuertos() {
        // Given
        Puerto p1 = new Puerto(1L, "Puerto Norte", "Santa Marta");
        Puerto p2 = new Puerto(2L, "Puerto Sur", "Barranquilla");

        when(listarPuertosUseCase.listarPuertos()).thenReturn(List.of(p1, p2));

        // When
        ResponseEntity<List<PuertoResponse>> response = puertoController.listarPuertos();

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("Puerto Norte", response.getBody().get(0).nombre());
        verify(listarPuertosUseCase).listarPuertos();
    }

    @Test
    void crearPuerto_lanzaExcepcion_siUseCaseFalla() {
        // Given
        PuertoRequest request = new PuertoRequest("Puerto Bravo", "Cartagena");
        when(registrarPuertoUseCase.registrarPuerto(any())).thenThrow(new RuntimeException("Error creando puerto"));

        // When / Then
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            puertoController.crearPuerto(request);
        });

        assertEquals("Error creando puerto", ex.getMessage());
        verify(registrarPuertoUseCase).registrarPuerto(any());
    }

    @Test
    void listarPuertos_lanzaExcepcion_siUseCaseFalla() {
        // Given
        when(listarPuertosUseCase.listarPuertos()).thenThrow(new RuntimeException("No se pudieron obtener los puertos"));

        // When / Then
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            puertoController.listarPuertos();
        });

        assertEquals("No se pudieron obtener los puertos", ex.getMessage());
        verify(listarPuertosUseCase).listarPuertos();
    }
}
