package com.empresa.gestionLogistica.infrastructure.controller;

import com.empresa.gestionLogistica.application.port.in.puertoUseCases.ListarPuertosUseCase;
import com.empresa.gestionLogistica.application.port.in.puertoUseCases.RegistrarPuertoUseCase;
import com.empresa.gestionLogistica.domain.model.Puerto;
import com.empresa.gestionLogistica.infrastructure.controller.dto.puertosDto.PuertoRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.puertosDto.PuertoResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/puertos")
public class PuertoController {

    private final RegistrarPuertoUseCase registrarPuertoUseCase;
    private final ListarPuertosUseCase listarPuertosUseCase;

    public PuertoController(RegistrarPuertoUseCase registrarPuertoUseCase, ListarPuertosUseCase listarPuertosUseCase) {
        this.registrarPuertoUseCase = registrarPuertoUseCase;
        this.listarPuertosUseCase = listarPuertosUseCase;
    }

    @PostMapping("/crearPuerto")
    public ResponseEntity<PuertoResponse> crearPuerto(@Valid @RequestBody PuertoRequest puertoRequest) {
        final Puerto puerto = new Puerto(null, puertoRequest.nombre(), puertoRequest.ubicacion());
        final Puerto puertoCreado = registrarPuertoUseCase.registrarPuerto(puerto);

        PuertoResponse response = new PuertoResponse(
                puertoCreado.idPuerto(),
                puertoCreado.nombre(),
                puertoCreado.ubicacion(),
                null
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/listarPuertos")
    public ResponseEntity<List<PuertoResponse>> listarPuertos() {
        List<PuertoResponse> response = listarPuertosUseCase.listarPuertos()
                .stream()
                .map(puerto -> new PuertoResponse(
                        puerto.idPuerto(),
                        puerto.nombre(),
                        puerto.ubicacion(),
                        null
                ))
                .toList();

        return ResponseEntity.ok(response);
    }
}
