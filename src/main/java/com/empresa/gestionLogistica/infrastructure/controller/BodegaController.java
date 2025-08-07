package com.empresa.gestionLogistica.infrastructure.controller;

import com.empresa.gestionLogistica.application.port.in.bodegaUseCases.ListarBodegasUseCase;
import com.empresa.gestionLogistica.application.port.in.bodegaUseCases.RegistrarBodegaUseCase;
import com.empresa.gestionLogistica.domain.model.Bodega;
import com.empresa.gestionLogistica.infrastructure.controller.dto.bodegasDto.BodegaRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.bodegasDto.BodegaResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bodegas")
public class BodegaController {

    private final RegistrarBodegaUseCase registrarBodegaUseCase;
    private final ListarBodegasUseCase listarBodegasUseCase;

    public BodegaController(RegistrarBodegaUseCase registrarBodegaUseCase, ListarBodegasUseCase listarBodegasUseCase) {
        this.registrarBodegaUseCase = registrarBodegaUseCase;
        this.listarBodegasUseCase = listarBodegasUseCase;
    }

    @PostMapping("/crearBodega")
    public ResponseEntity<BodegaResponse> crearBodega(@Valid @RequestBody BodegaRequest bodegaRequest) {
        final Bodega bodega = new Bodega(null, bodegaRequest.nombre(), bodegaRequest.ubicacion());

        final Bodega bodegaCreada = registrarBodegaUseCase.registrarBodega(bodega);

        BodegaResponse response = new BodegaResponse(
                bodegaCreada.idBodega(),
                bodegaCreada.nombre(),
                bodegaCreada.ubicacion(),
                null
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/listarBodegas")
    public ResponseEntity<List<BodegaResponse>> listarBodegas() {
        List<BodegaResponse> bodegas = listarBodegasUseCase.listarBodegas()
                .stream()
                .map(bodega -> new BodegaResponse(
                        bodega.idBodega(),
                        bodega.nombre(),
                        bodega.ubicacion(),
                        null
                ))
                .toList();

        return ResponseEntity.ok(bodegas);
    }
}
