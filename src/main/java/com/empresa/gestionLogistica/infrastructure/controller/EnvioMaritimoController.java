package com.empresa.gestionLogistica.infrastructure.controller;

import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.EliminarEnvioMaritimoUseCase;
import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.ListarEnviosMaritimosUseCase;
import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.ModificarEnvioMaritimoUseCase;
import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.RegistrarEnvioMaritimoUseCase;
import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosMaritimosDto.EnvioMaritimoDetalleResponse;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosMaritimosDto.EnvioMaritimoRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.enviosMaritimosDto.EnvioMaritimoResponse;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/enviosMaritimos")
public class EnvioMaritimoController {

    private final RegistrarEnvioMaritimoUseCase registrarEnvioMaritimoUseCase;
    private final ListarEnviosMaritimosUseCase listarEnviosMaritimosUseCase;
    private final ModificarEnvioMaritimoUseCase modificarEnvioMaritimoUseCase;
    private final EliminarEnvioMaritimoUseCase eliminarEnvioMaritimoUseCase;

    public EnvioMaritimoController(RegistrarEnvioMaritimoUseCase registrarEnvioMaritimoUseCase, ListarEnviosMaritimosUseCase listarEnviosMaritimosUseCase, ModificarEnvioMaritimoUseCase modificarEnvioMaritimoUseCase, EliminarEnvioMaritimoUseCase eliminarEnvioMaritimoUseCase) {
        this.registrarEnvioMaritimoUseCase = registrarEnvioMaritimoUseCase;
        this.listarEnviosMaritimosUseCase = listarEnviosMaritimosUseCase;
        this.modificarEnvioMaritimoUseCase = modificarEnvioMaritimoUseCase;
        this.eliminarEnvioMaritimoUseCase = eliminarEnvioMaritimoUseCase;
    }


    @PostMapping("/crearEnvioMaritimo")
    public ResponseEntity<EnvioMaritimoResponse> registrarEnvio(@Valid @RequestBody EnvioMaritimoRequest envioMaritimoRequest) {
        EnvioMaritimo envioMaritimo = new EnvioMaritimo(
                null,
                envioMaritimoRequest.fechaRegistro(),
                envioMaritimoRequest.fechaEntrega(),
                envioMaritimoRequest.precioEnvio(),
                envioMaritimoRequest.numeroFlota(),
                envioMaritimoRequest.cantidadProducto(),
                envioMaritimoRequest.cliente(),
                envioMaritimoRequest.producto(),
                envioMaritimoRequest.puerto()
        );

        EnvioMaritimo enviado = registrarEnvioMaritimoUseCase.registrarEnvioMaritimo(envioMaritimo);

        EnvioMaritimoResponse response = new EnvioMaritimoResponse(
                enviado.numeroGuia(),
                enviado.fechaRegistro(),
                enviado.fechaEntrega(),
                enviado.precioEnvio(),
                enviado.numeroFlota(),
                enviado.cantidadProducto(),
                enviado.cliente(),
                enviado.producto(),
                enviado.puerto()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/listarEnviosMaritimos")
    public ResponseEntity<List<EnvioMaritimoDetalleResponse>> listarEnviosMaritimos() {
        List<EnvioMaritimoDetalleResponse> responseList = listarEnviosMaritimosUseCase.listarEnviosMaritimos()
                .stream()
                .map(envioMaritimo -> new EnvioMaritimoDetalleResponse(
                        envioMaritimo.numeroGuia(),
                        envioMaritimo.fechaRegistro(),
                        envioMaritimo.fechaEntrega(),
                        envioMaritimo.precioEnvio(),
                        envioMaritimo.numeroFlota(),
                        envioMaritimo.cantidadProducto(),
                        envioMaritimo.cliente().idCliente(),
                        envioMaritimo.cliente().nombre(),
                        envioMaritimo.producto().idProducto(),
                        envioMaritimo.producto().nombre(),
                        envioMaritimo.producto().tipoProducto(),
                        envioMaritimo.puerto().idPuerto(),
                        envioMaritimo.puerto().nombre()
                ))
                .toList();

        return ResponseEntity.ok(responseList);
    }

    @PutMapping("/modificarEnvioMaritimo/{numeroGuia}")
    public ResponseEntity<EnvioMaritimoResponse> modificarEnvioMaritimo(
            @PathVariable Long numeroGuia,
            @Valid @RequestBody EnvioMaritimoRequest envioMaritimoRequest) {

        EnvioMaritimo envioModificado = new EnvioMaritimo(
                numeroGuia,
                envioMaritimoRequest.fechaRegistro(),
                envioMaritimoRequest.fechaEntrega(),
                envioMaritimoRequest.precioEnvio(),
                envioMaritimoRequest.numeroFlota(),
                envioMaritimoRequest.cantidadProducto(),
                envioMaritimoRequest.cliente(),
                envioMaritimoRequest.producto(),
                envioMaritimoRequest.puerto()
        );

        EnvioMaritimo envioMaritimoActualizado = modificarEnvioMaritimoUseCase
                .modificarEnvioMaritimo(numeroGuia, envioModificado);

        EnvioMaritimoResponse response = new EnvioMaritimoResponse(
                envioMaritimoActualizado.numeroGuia(),
                envioMaritimoActualizado.fechaRegistro(),
                envioMaritimoActualizado.fechaEntrega(),
                envioMaritimoActualizado.precioEnvio(),
                envioMaritimoActualizado.numeroFlota(),
                envioMaritimoActualizado.cantidadProducto(),
                envioMaritimoActualizado.cliente(),
                envioMaritimoActualizado.producto(),
                envioMaritimoActualizado.puerto()
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/eliminarEnvioMaritimo/{numeroGuia}")
    public ResponseEntity<Map<String, Object>> eliminarEnvioMaritimo(@PathVariable Long numeroGuia) {
        EnvioMaritimo envioEliminado = eliminarEnvioMaritimoUseCase.eliminarEnvioMaritimo(numeroGuia);

        EnvioMaritimoResponse response = new EnvioMaritimoResponse(
                envioEliminado.numeroGuia(),
                envioEliminado.fechaRegistro(),
                envioEliminado.fechaEntrega(),
                envioEliminado.precioEnvio(),
                envioEliminado.numeroFlota(),
                envioEliminado.cantidadProducto(),
                envioEliminado.cliente(),
                envioEliminado.producto(),
                envioEliminado.puerto()
        );

        Map<String, Object> envio = new HashMap<>();
        envio.put("mensaje", "El envío maritimo fue eliminado correctamente");
        envio.put("envio", response);

        return ResponseEntity.ok(envio);
    }
}
