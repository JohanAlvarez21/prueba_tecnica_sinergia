package com.empresa.gestionLogistica;

import com.empresa.gestionLogistica.application.port.in.clienteUseCases.ListarClientesUseCase;
import com.empresa.gestionLogistica.application.port.in.clienteUseCases.RegistrarClienteUseCase;
import com.empresa.gestionLogistica.domain.model.Cliente;
import com.empresa.gestionLogistica.infrastructure.controller.ClienteController;
import com.empresa.gestionLogistica.infrastructure.controller.dto.clientesDto.ClienteRequest;

import com.empresa.gestionLogistica.infrastructure.controller.dto.clientesDto.ClienteResponse;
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
class ClienteControllerTest {

    @Mock
    private RegistrarClienteUseCase registrarClienteUseCase;

    @Mock
    private ListarClientesUseCase listarClientesUseCase;

    @InjectMocks
    private ClienteController clienteController;

    @Test
    void crearCliente_retornarCreated_ClienteResponse() {
        // Given
        ClienteRequest request = new ClienteRequest("Juan", "Pérez", "123456", "Calle Falsa 123");
        Cliente clienteCreado = new Cliente(1L, "Juan", "Pérez", "123456", "Calle Falsa 123");

        when(registrarClienteUseCase.registrarCliente(any(Cliente.class))).thenReturn(clienteCreado);

        // When
        ResponseEntity<ClienteResponse> response = clienteController.crearCliente(request);

        // Then
        assertEquals(201, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("Juan", response.getBody().nombre());
        verify(registrarClienteUseCase).registrarCliente(any(Cliente.class));
    }

    @Test
    void listarClientes_retornaOk_ListaDeClientes() {
        // Given
        Cliente cliente1 = new Cliente(1L, "Ana", "Lopez", "555123", "Carrera 5");
        Cliente cliente2 = new Cliente(2L, "Luis", "Gomez", "555456", "Carrera 6");

        when(listarClientesUseCase.listarClientes()).thenReturn(List.of(cliente1, cliente2));

        // When
        ResponseEntity<List<ClienteResponse>> response = clienteController.listarClientes();

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("Ana", response.getBody().get(0).nombre());
        verify(listarClientesUseCase).listarClientes();
    }

    @Test
    void crearCliente_lanzaExcepcion_siUseCaseFalla() {
        // Given
        ClienteRequest request = new ClienteRequest("Juan", "Pérez", "123456", "Calle Falsa 123");
        when(registrarClienteUseCase.registrarCliente(any())).thenThrow(new RuntimeException("Error inesperado"));

        // When / Then
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            clienteController.crearCliente(request);
        });

        assertEquals("Error inesperado", ex.getMessage());
        verify(registrarClienteUseCase).registrarCliente(any());
    }

    @Test
    void listarClientes_lanzaExcepcion_siUseCaseFalla() {
        // Given
        when(listarClientesUseCase.listarClientes()).thenThrow(new RuntimeException("Base de datos caída"));

        // When / Then
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            clienteController.listarClientes();
        });

        assertEquals("Base de datos caída", ex.getMessage());
        verify(listarClientesUseCase).listarClientes();
    }
}