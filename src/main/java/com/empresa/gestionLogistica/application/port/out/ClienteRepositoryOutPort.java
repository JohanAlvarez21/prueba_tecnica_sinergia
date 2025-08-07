package com.empresa.gestionLogistica.application.port.out;

import com.empresa.gestionLogistica.domain.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepositoryOutPort {
    Cliente save(Cliente cliente);
    List<Cliente> listarClientes();
    //Optional<Cliente> findClienteById(Long id);
}
