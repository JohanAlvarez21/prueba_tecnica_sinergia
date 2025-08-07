package com.empresa.gestionLogistica.application.service;

import com.empresa.gestionLogistica.application.port.in.clienteUseCases.ListarClientesUseCase;
import com.empresa.gestionLogistica.application.port.in.clienteUseCases.RegistrarClienteUseCase;
import com.empresa.gestionLogistica.application.port.out.ClienteRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.Cliente;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService implements RegistrarClienteUseCase, ListarClientesUseCase {

    private final ClienteRepositoryOutPort clienteRepositoryOutPort;

    public ClienteService(ClienteRepositoryOutPort clienteRepositoryOutPort) {
        this.clienteRepositoryOutPort = clienteRepositoryOutPort;
    }

    @Override
    public Cliente registrarCliente(Cliente cliente) {
        return clienteRepositoryOutPort.save(cliente);
    }

    @Override
    public List<Cliente> listarClientes() {
        return clienteRepositoryOutPort.listarClientes();
    }

//    @Override
//    public Optional<Usuario> findUsuarioById(Long id) {
//
//        return usuarioRepositorioOutPort.findUsuarioById(id);
//    }
}
