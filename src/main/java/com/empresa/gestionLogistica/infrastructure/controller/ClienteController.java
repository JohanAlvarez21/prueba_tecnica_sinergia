package com.empresa.gestionLogistica.infrastructure.controller;

import com.empresa.gestionLogistica.application.port.in.clienteUseCases.ListarClientesUseCase;
import com.empresa.gestionLogistica.application.port.in.clienteUseCases.RegistrarClienteUseCase;
import com.empresa.gestionLogistica.domain.model.Cliente;
import com.empresa.gestionLogistica.infrastructure.controller.dto.clientesDto.ClienteRequest;
import com.empresa.gestionLogistica.infrastructure.controller.dto.clientesDto.ClienteResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final RegistrarClienteUseCase registrarClienteUseCase;
    private final ListarClientesUseCase listarClientesUseCase;

    public ClienteController(RegistrarClienteUseCase registrarClienteUseCase, ListarClientesUseCase listarClientesUseCase) {
        this.registrarClienteUseCase = registrarClienteUseCase;
        this.listarClientesUseCase = listarClientesUseCase;
    }

    @PostMapping("/crearCliente")
    public ResponseEntity<ClienteResponse> crearCliente(@Valid @RequestBody ClienteRequest clienteRequest) {
        final Cliente cliente = new Cliente(null,
                clienteRequest.nombre(),
                clienteRequest.apellido(),
                clienteRequest.telefono(),
                clienteRequest.direccion());

        final Cliente clienteCreado = registrarClienteUseCase.registrarCliente(cliente);

        ClienteResponse response = new ClienteResponse(
                clienteCreado.idCliente(),
                clienteCreado.nombre(),
                clienteCreado.apellido(),
                clienteCreado.telefono(),
                clienteCreado.direccion(),
                null,
                null
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping("/listarClientes")
    public ResponseEntity<List<ClienteResponse>> listarClientes() {
        List<ClienteResponse> clientes = listarClientesUseCase.listarClientes()
                .stream()
                .map(cliente -> new ClienteResponse(
                        cliente.idCliente(),
                        cliente.nombre(),
                        cliente.apellido(),
                        cliente.direccion(),
                        cliente.telefono(),
                        null,
                        null
                ))
                .toList();

        return ResponseEntity.ok(clientes);
    }

}
