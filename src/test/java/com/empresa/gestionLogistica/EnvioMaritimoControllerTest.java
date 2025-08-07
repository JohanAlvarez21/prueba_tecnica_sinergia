package com.empresa.gestionLogistica;

import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.EliminarEnvioMaritimoUseCase;
import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.ListarEnviosMaritimosUseCase;
import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.ModificarEnvioMaritimoUseCase;
import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.RegistrarEnvioMaritimoUseCase;
import com.empresa.gestionLogistica.domain.model.*;
import com.empresa.gestionLogistica.infrastructure.controller.EnvioMaritimoController;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosMaritimosDto.EnvioMaritimoDetalleResponse;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosMaritimosDto.EnvioMaritimoRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosMaritimosDto.EnvioMaritimoResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EnvioMaritimoControllerTest {

    @Mock
    private RegistrarEnvioMaritimoUseCase registrarEnvioMaritimoUseCase;

    @Mock
    private ListarEnviosMaritimosUseCase listarEnviosMaritimosUseCase;

    @Mock
    private ModificarEnvioMaritimoUseCase modificarEnvioMaritimoUseCase;

    @Mock
    private EliminarEnvioMaritimoUseCase eliminarEnvioMaritimoUseCase;

    @InjectMocks
    private EnvioMaritimoController envioMaritimoController;

    @Test
    void testCrearEnvioMaritimoExitoso() {
        EnvioMaritimoRequest request = new EnvioMaritimoRequest(
                LocalDate.now(), LocalDate.now().plusDays(3), 500.0,
                "Puerto de Buenaventura", 20,1L,
                1L, 1L
        );

        EnvioMaritimo envio = new EnvioMaritimo(
                1L, request.fechaRegistro(), request.fechaEntrega(), request.precioEnvio(),
                request.numeroFlota(), request.cantidadProducto(),
                request.cliente(), request.producto(), request.puerto()
        );

        when(registrarEnvioMaritimoUseCase.registrarEnvioMaritimo(any())).thenReturn(envio);

        ResponseEntity<EnvioMaritimoResponse> response = envioMaritimoController.registrarEnvio(request);

        assertEquals(201, response.getStatusCodeValue());
        assertEquals(envio.numeroGuia(), response.getBody().numeroGuia());
    }

    @Test
    void listarEnviosMaritimos_retornaOk_ListaDeEnvios() {
        EnvioMaritimo envio1 = new EnvioMaritimo(
                1L, LocalDate.of(2025, 8, 1), LocalDate.of(2025, 8, 10), 600.0,
                "Puerto A", 10, 1L, 1L, 1L
        );
        EnvioMaritimo envio2 = new EnvioMaritimo(
                2L, LocalDate.of(2025, 8, 2), LocalDate.of(2025, 8, 12), 800.0,
                "Puerto C", 10, 2L, 2L, 2L
        );

        Cliente cliente1 = new Cliente(1L, "Carlos", "Martínez", "Calle 1", "123456789");
        Producto producto1 = new Producto(1L, "Consola", "PlayStation 5", "Videojuegos");
        Puerto puerto1 = new Puerto(1L, "Puerto Central", "Cra. 12 #45-67");

        Cliente cliente2 = new Cliente(2L, "Ana", "López", "Carrera 45", "987654321");
        Producto producto2 = new Producto(2L, "Televisor", "Smart TV", "Electrodomésticos");
        Puerto puerto2 = new Puerto(2L, "Puerto Medio", "Cra. 15 #45-67");

        EnvioMaritimoDetalle detalle1 = new EnvioMaritimoDetalle(
                envio1.numeroGuia(), envio1.fechaRegistro(), envio1.fechaEntrega(), envio1.precioEnvio(),
                envio1.numeroFlota(), envio1.cantidadProducto(),
                cliente1, producto1, puerto1
        );

        EnvioMaritimoDetalle detalle2 = new EnvioMaritimoDetalle(
                envio2.numeroGuia(), envio2.fechaRegistro(), envio2.fechaEntrega(), envio2.precioEnvio(),
                envio2.numeroFlota(), envio2.cantidadProducto(),
                cliente2, producto2, puerto2
        );

        when(listarEnviosMaritimosUseCase.listarEnviosMaritimos())
                .thenReturn(List.of(detalle1, detalle2));

        ResponseEntity<List<EnvioMaritimoDetalleResponse>> response = envioMaritimoController.listarEnviosMaritimos();

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("Puerto A", response.getBody().get(0).numeroFlota());
        assertEquals("Puerto C", response.getBody().get(1).numeroFlota());
        verify(listarEnviosMaritimosUseCase).listarEnviosMaritimos();
    }

    @Test
    void testModificarEnvioMaritimoExitoso() {
        Long numeroGuia = 1L;

        EnvioMaritimoRequest request = new EnvioMaritimoRequest(
                LocalDate.now(), LocalDate.now().plusDays(4), 700.0,
                "Puerto X", 10,1L, 1L, 1L
        );

        EnvioMaritimo actualizado = new EnvioMaritimo(
                numeroGuia, request.fechaRegistro(), request.fechaEntrega(), request.precioEnvio(),
                request.numeroFlota(), request.cantidadProducto(),
                request.cliente(), request.producto(), request.puerto()
        );

        when(modificarEnvioMaritimoUseCase.modificarEnvioMaritimo(eq(numeroGuia), any()))
                .thenReturn(actualizado);

        ResponseEntity<EnvioMaritimoResponse> response = envioMaritimoController.modificarEnvioMaritimo(numeroGuia, request);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(numeroGuia, response.getBody().numeroGuia());
    }

    @Test
    void testEliminarEnvioMaritimoExitoso() {
        Long numeroGuia = 1L;
        EnvioMaritimo envio = new EnvioMaritimo(
                numeroGuia, LocalDate.now(), LocalDate.now().plusDays(1), 300.0,
                "Puerto X", 10, 1L, 1L, 1L
        );

        when(eliminarEnvioMaritimoUseCase.eliminarEnvioMaritimo(numeroGuia)).thenReturn(envio);

        ResponseEntity<Map<String, Object>> response = envioMaritimoController.eliminarEnvioMaritimo(numeroGuia);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("El envío maritimo fue eliminado correctamente", response.getBody().get("mensaje"));
    }

    // --- Tests que fallan exitosamente ---

    @Test
    void testCrearEnvioMaritimoFalla() {
        EnvioMaritimoRequest request = mock(EnvioMaritimoRequest.class);

        when(registrarEnvioMaritimoUseCase.registrarEnvioMaritimo(any()))
                .thenThrow(new RuntimeException("Error al crear"));

        assertThrows(RuntimeException.class, () -> envioMaritimoController.registrarEnvio(request));
    }

    @Test
    void testListarEnviosMaritimosFalla() {
        when(listarEnviosMaritimosUseCase.listarEnviosMaritimos())
                .thenThrow(new RuntimeException("Error al listar"));

        assertThrows(RuntimeException.class, () -> envioMaritimoController.listarEnviosMaritimos());
    }
}
