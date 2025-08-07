package com.empresa.gestionLogistica.infrastructure.controller;

import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.EliminarEnvioTerrestreUseCase;
import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.ListarEnviosTerrestresUseCase;
import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.ModificarEnvioTerrestreUseCase;
import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.RegistrarEnvioTerrestreUseCase;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosTerrestresDto.EnvioTerrestreDetalleResponse;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosTerrestresDto.EnvioTerrestreRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosTerrestresDto.EnvioTerrestreResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/enviosTerrestres")
public class EnvioTerrestreController {

    private final RegistrarEnvioTerrestreUseCase registrarEnvioTerrestreUseCase;
    private final ListarEnviosTerrestresUseCase listarEnviosTerrestresUseCase;
    private final ModificarEnvioTerrestreUseCase modificarEnvioTerrestreUseCase;
    private final EliminarEnvioTerrestreUseCase eliminarEnvioTerrestreUseCase;

    public EnvioTerrestreController(RegistrarEnvioTerrestreUseCase registrarEnvioTerrestreUseCase, ListarEnviosTerrestresUseCase listarEnviosTerrestresUseCase, ModificarEnvioTerrestreUseCase modificarEnvioTerrestreUseCase, EliminarEnvioTerrestreUseCase eliminarEnvioTerrestreUseCase) {
        this.registrarEnvioTerrestreUseCase = registrarEnvioTerrestreUseCase;
        this.listarEnviosTerrestresUseCase = listarEnviosTerrestresUseCase;
        this.modificarEnvioTerrestreUseCase = modificarEnvioTerrestreUseCase;
        this.eliminarEnvioTerrestreUseCase = eliminarEnvioTerrestreUseCase;
    }


    @PostMapping("/crearEnvioTerrestre")
    public ResponseEntity<EnvioTerrestreResponse> registrarEnvio(@Valid @RequestBody EnvioTerrestreRequest envioTerrestreRequest) {
        EnvioTerrestre envioTerrestre = new EnvioTerrestre(
                null,
                envioTerrestreRequest.fechaRegistro(),
                envioTerrestreRequest.fechaEntrega(),
                envioTerrestreRequest.precioEnvio(),
                envioTerrestreRequest.placaVehiculo(),
                envioTerrestreRequest.cantidadProducto(),
                envioTerrestreRequest.cliente(),
                envioTerrestreRequest.producto(),
                envioTerrestreRequest.bodega()
        );

        EnvioTerrestre envioterrestreGuardado = registrarEnvioTerrestreUseCase.registrarEnvioTerrestre(envioTerrestre);

        EnvioTerrestreResponse response = new EnvioTerrestreResponse(
                envioterrestreGuardado.numeroGuia(),
                envioterrestreGuardado.fechaRegistro(),
                envioterrestreGuardado.fechaEntrega(),
                envioterrestreGuardado.precioEnvio(),
                envioterrestreGuardado.placaVehiculo(),
                envioterrestreGuardado.cantidadProducto(),
                envioterrestreGuardado.cliente(),
                envioterrestreGuardado.producto(),
                envioterrestreGuardado.bodega()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/listarEnviosTerrestres")
    public ResponseEntity<List<EnvioTerrestreDetalleResponse>> listarEnviosTerrestres() {
        List<EnvioTerrestreDetalleResponse> lista = listarEnviosTerrestresUseCase.listarEnviosTerrestres()
                .stream()
                .map(envioTerrestre -> new EnvioTerrestreDetalleResponse(
                        envioTerrestre.numeroGuia(),
                        envioTerrestre.fechaRegistro(),
                        envioTerrestre.fechaEntrega(),
                        envioTerrestre.precioEnvio(),
                        envioTerrestre.placaVehiculo(),
                        envioTerrestre.cantidadProducto(),
                        envioTerrestre.cliente().idCliente(),
                        envioTerrestre.cliente().nombre(),
                        envioTerrestre.producto().idProducto(),
                        envioTerrestre.producto().nombre(),
                        envioTerrestre.producto().tipoProducto(),
                        envioTerrestre.bodega().idBodega(),
                        envioTerrestre.bodega().nombre()
                ))
                .toList();

        return ResponseEntity.ok(lista);
    }

    @PutMapping("/modificarEnvioTerrestre/{numeroGuia}")
    public ResponseEntity<EnvioTerrestreResponse> modificarEnvioTerrestre(
            @PathVariable Long numeroGuia,
            @Valid @RequestBody EnvioTerrestreRequest envioTerrestreRequest) {

        EnvioTerrestre envioModificado = new EnvioTerrestre(
                numeroGuia,
                envioTerrestreRequest.fechaRegistro(),
                envioTerrestreRequest.fechaEntrega(),
                envioTerrestreRequest.precioEnvio(),
                envioTerrestreRequest.placaVehiculo(),
                envioTerrestreRequest.cantidadProducto(),
                envioTerrestreRequest.cliente(),
                envioTerrestreRequest.producto(),
                envioTerrestreRequest.bodega()
        );

        EnvioTerrestre envioTerrestreActualizado = modificarEnvioTerrestreUseCase
                .modificarEnvioTerrestre(numeroGuia, envioModificado);

        EnvioTerrestreResponse response = new EnvioTerrestreResponse(
                envioTerrestreActualizado.numeroGuia(),
                envioTerrestreActualizado.fechaRegistro(),
                envioTerrestreActualizado.fechaEntrega(),
                envioTerrestreActualizado.precioEnvio(),
                envioTerrestreActualizado.placaVehiculo(),
                envioTerrestreActualizado.cantidadProducto(),
                envioTerrestreActualizado.cliente(),
                envioTerrestreActualizado.producto(),
                envioTerrestreActualizado.bodega()
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/eliminarEnvioTerrestre/{numeroGuia}")
    public ResponseEntity<Map<String, Object>> eliminarEnvioTerrestre(@PathVariable Long numeroGuia) {
        EnvioTerrestre envioEliminado = eliminarEnvioTerrestreUseCase.eliminarEnvioTerrestre(numeroGuia);

        EnvioTerrestreResponse response = new EnvioTerrestreResponse(
                envioEliminado.numeroGuia(),
                envioEliminado.fechaRegistro(),
                envioEliminado.fechaEntrega(),
                envioEliminado.precioEnvio(),
                envioEliminado.placaVehiculo(),
                envioEliminado.cantidadProducto(),
                envioEliminado.cliente(),
                envioEliminado.producto(),
                envioEliminado.bodega()
        );

        Map<String, Object> envio = new HashMap<>();
        envio.put("mensaje", "El envío terrestre fue eliminado correctamente");
        envio.put("envio", response);

        return ResponseEntity.ok(envio);
    }
}
