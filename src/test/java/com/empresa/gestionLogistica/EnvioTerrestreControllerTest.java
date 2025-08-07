package com.empresa.gestionLogistica;

import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.EliminarEnvioTerrestreUseCase;
import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.ListarEnviosTerrestresUseCase;
import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.ModificarEnvioTerrestreUseCase;
import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.RegistrarEnvioTerrestreUseCase;
import com.empresa.gestionLogistica.domain.model.*;
import com.empresa.gestionLogistica.infrastructure.controller.EnvioTerrestreController;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosTerrestresDto.EnvioTerrestreDetalleResponse;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosTerrestresDto.EnvioTerrestreRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosTerrestresDto.EnvioTerrestreResponse;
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
public class EnvioTerrestreControllerTest {

    @Mock
    private RegistrarEnvioTerrestreUseCase registrarEnvioTerrestreUseCase;

    @Mock
    private ListarEnviosTerrestresUseCase listarEnviosTerrestresUseCase;

    @Mock
    private ModificarEnvioTerrestreUseCase modificarEnvioTerrestreUseCase;

    @Mock
    private EliminarEnvioTerrestreUseCase eliminarEnvioTerrestreUseCase;

    @InjectMocks
    private EnvioTerrestreController envioTerrestreController;

    @Test
    void testCrearEnvioTerrestreExitoso() {
        EnvioTerrestreRequest request = new EnvioTerrestreRequest(
                LocalDate.now(), LocalDate.now().plusDays(1), 200.0,
                "XYZ-123", 5,
                1L,
                1L,
                1L
        );

        EnvioTerrestre envio = new EnvioTerrestre(
                1L, request.fechaRegistro(), request.fechaEntrega(), request.precioEnvio(),
                request.placaVehiculo(), request.cantidadProducto(),
                request.cliente(), request.producto(), request.bodega()
        );

        when(registrarEnvioTerrestreUseCase.registrarEnvioTerrestre(any())).thenReturn(envio);

        ResponseEntity<EnvioTerrestreResponse> response = envioTerrestreController.registrarEnvio(request);

        assertEquals(201, response.getStatusCodeValue());
        assertEquals(envio.numeroGuia(), response.getBody().numeroGuia());
    }

    @Test
    void listarEnviosTerrestres_retornaOk_ListaDeEnvios() {
        // Given
        EnvioTerrestre envio1 = new EnvioTerrestre(
                1L,
                LocalDate.of(2025, 8, 1),
                LocalDate.of(2025, 8, 3),
                200.0,
                "AAA-111",
                2,
                1L,
                1L,
                1L
        );

        EnvioTerrestre envio2 = new EnvioTerrestre(
                2L,
                LocalDate.of(2025, 8, 2),
                LocalDate.of(2025, 8, 4),
                300.0,
                "BBB-222",
                5,
                2L,
                2L,
                2L
        );

        Cliente cliente1 = new Cliente(1L, "Carlos", "Martínez", "Calle 1", "123456789");
        Producto producto1 = new Producto(1L, "Teclado", "Teclado gamer", "Electrónica");
        Bodega bodega1 = new Bodega(1L, "Bodega Norte", "Av. Siempre Viva");

        Cliente cliente2 = new Cliente(2L, "Ana", "López", "Carrera 45", "987654321");
        Producto producto2 = new Producto(2L, "Mouse", "Mouse inalámbrico", "Electrónica");
        Bodega bodega2 = new Bodega(2L, "Bodega Sur", "Calle Falsa 123");

        // Convertimos a EnvioTerrestreDetalle
        EnvioTerrestreDetalle detalle1 = new EnvioTerrestreDetalle(
                envio1.numeroGuia(),
                envio1.fechaRegistro(),
                envio1.fechaEntrega(),
                envio1.precioEnvio(),
                envio1.placaVehiculo(),
                envio1.cantidadProducto(),
                cliente1,
                producto1,
                bodega1
        );

        EnvioTerrestreDetalle detalle2 = new EnvioTerrestreDetalle(
                envio2.numeroGuia(),
                envio2.fechaRegistro(),
                envio2.fechaEntrega(),
                envio2.precioEnvio(),
                envio2.placaVehiculo(),
                envio2.cantidadProducto(),
                cliente2,
                producto2,
                bodega2
        );

        when(listarEnviosTerrestresUseCase.listarEnviosTerrestres())
                .thenReturn(List.of(detalle1, detalle2));

        // When
        ResponseEntity<List<EnvioTerrestreDetalleResponse>> response = envioTerrestreController.listarEnviosTerrestres();

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("AAA-111", response.getBody().get(0).placaVehiculo());
        assertEquals("BBB-222", response.getBody().get(1).placaVehiculo());
        verify(listarEnviosTerrestresUseCase).listarEnviosTerrestres();
    }

    @Test
    void testModificarEnvioTerrestreExitoso() {
        Long numeroGuia = 1L;

        EnvioTerrestreRequest request = new EnvioTerrestreRequest(
                LocalDate.now(), LocalDate.now().plusDays(2), 180.0,
                "QWE-789", 10,
                1L,
                1L,
                1L
        );

        EnvioTerrestre actualizado = new EnvioTerrestre(
                numeroGuia, request.fechaRegistro(), request.fechaEntrega(), request.precioEnvio(),
                request.placaVehiculo(), request.cantidadProducto(),
                request.cliente(), request.producto(), request.bodega()
        );

        when(modificarEnvioTerrestreUseCase.modificarEnvioTerrestre(eq(numeroGuia), any()))
                .thenReturn(actualizado);

        ResponseEntity<EnvioTerrestreResponse> response = envioTerrestreController.modificarEnvioTerrestre(numeroGuia, request);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(numeroGuia, response.getBody().numeroGuia());
    }

    @Test
    void testEliminarEnvioTerrestreExitoso() {
        Long numeroGuia = 1L;
        EnvioTerrestre envio = new EnvioTerrestre(
                numeroGuia, LocalDate.now(), LocalDate.now().plusDays(1), 120.0,
                "TYU-654", 2,
                1L,
                1L,
                1L
        );

        when(eliminarEnvioTerrestreUseCase.eliminarEnvioTerrestre(numeroGuia)).thenReturn(envio);

        ResponseEntity<Map<String, Object>> response = envioTerrestreController.eliminarEnvioTerrestre(numeroGuia);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("El envío terrestre fue eliminado correctamente", response.getBody().get("mensaje"));
    }

    // --- Tests que fallan exitosamente ---

    @Test
    void testCrearEnvioTerrestreFalla() {
        EnvioTerrestreRequest request = mock(EnvioTerrestreRequest.class);

        when(registrarEnvioTerrestreUseCase.registrarEnvioTerrestre(any()))
                .thenThrow(new RuntimeException("Error al crear"));

        assertThrows(RuntimeException.class, () -> envioTerrestreController.registrarEnvio(request));
    }

    @Test
    void testListarEnviosTerrestresFalla() {
        when(listarEnviosTerrestresUseCase.listarEnviosTerrestres())
                .thenThrow(new RuntimeException("Error al listar"));

        assertThrows(RuntimeException.class, () -> envioTerrestreController.listarEnviosTerrestres());
    }
}