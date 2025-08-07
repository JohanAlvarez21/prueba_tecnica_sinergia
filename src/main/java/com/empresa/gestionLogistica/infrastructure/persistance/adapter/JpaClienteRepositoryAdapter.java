package com.empresa.gestionLogistica.infrastructure.persistance.adapter;


import com.empresa.gestionLogistica.application.port.out.ClienteRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.Cliente;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataClienteRepository;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.ClienteEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaClienteRepositoryAdapter implements ClienteRepositoryOutPort {

    private final SpringDataClienteRepository springDataClienteRepository;

    public JpaClienteRepositoryAdapter(SpringDataClienteRepository springDataClienteRepository) {
        this.springDataClienteRepository = springDataClienteRepository;
    }

    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity clienteEntity = new ClienteEntity(cliente.idCliente(), cliente.nombre(), cliente.apellido(),
                cliente.telefono(), cliente.direccion(), null, null);

        final ClienteEntity clienteGuardado = springDataClienteRepository.save(clienteEntity);
        return new Cliente(clienteGuardado.getIdCliente(), clienteGuardado.getNombre(), clienteGuardado.getApellido(),
                clienteGuardado.getTelefono(), clienteGuardado.getDireccion());
    }

    @Override
    public List<Cliente> listarClientes() {
        return springDataClienteRepository.findAll()
                .stream()
                .map(clienteEntity -> new Cliente(
                        clienteEntity.getIdCliente(),
                        clienteEntity.getNombre(),
                        clienteEntity.getApellido(),
                        clienteEntity.getDireccion(),
                        clienteEntity.getTelefono()
                )).collect(Collectors.toList());

    }

//    @Override
//    public Optional<Usuario> findClienteById(Long id) {
//        final UsuarioEntity usuarioEncontrado = springDataUsuarioRepositorio.findById(id).orElseThrow(
//                ()-> new IllegalArgumentException("Usuario no encontrado")
//        );
//        return Optional.of(new Usuario(usuarioEncontrado.getId(), usuarioEncontrado.getNombre(), usuarioEncontrado.getApellido()));
//    }
}
