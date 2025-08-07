package com.empresa.gestionLogistica.infrastructure.persistance.adapter;

import com.empresa.gestionLogistica.application.port.out.EnvioMaritimoRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.*;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.*;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataPuertoRepository;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataClienteRepository;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataEnvioMaritimoRepository;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataProductoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class JpaEnvioMaritimoRepositoryAdapter implements EnvioMaritimoRepositoryOutPort {

    private final SpringDataEnvioMaritimoRepository springDataEnvioMaritimoRepository;
    private final SpringDataClienteRepository springDataClienteRepository;
    private final SpringDataProductoRepository springDataProductoRepository;
    private final SpringDataPuertoRepository springDataPuertoRepository;

    public JpaEnvioMaritimoRepositoryAdapter(SpringDataEnvioMaritimoRepository springDataEnvioMaritimoRepository, SpringDataClienteRepository springDataClienteRepository, SpringDataProductoRepository springDataProductoRepository, SpringDataPuertoRepository springDataPuertoRepository) {
        this.springDataEnvioMaritimoRepository = springDataEnvioMaritimoRepository;
        this.springDataClienteRepository = springDataClienteRepository;
        this.springDataProductoRepository = springDataProductoRepository;
        this.springDataPuertoRepository = springDataPuertoRepository;
    }

    @Override
    public EnvioMaritimo save(EnvioMaritimo envioMaritimo) {

        ClienteEntity cliente = springDataClienteRepository.findById(envioMaritimo.cliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        ProductoEntity producto = springDataProductoRepository.findById(envioMaritimo.producto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        PuertoEntity puerto = springDataPuertoRepository.findById(envioMaritimo.puerto())
                .orElseThrow(() -> new RuntimeException("Puerto no encontrada"));

        EnvioMaritimoEntity envioMaritimoEntity = new EnvioMaritimoEntity(
                null,
                envioMaritimo.fechaRegistro(),
                envioMaritimo.fechaEntrega(),
                envioMaritimo.precioEnvio(),
                envioMaritimo.numeroFlota(),
                envioMaritimo.cantidadProducto(),
                cliente,
                producto,
                puerto
        );

        EnvioMaritimoEntity envioMaritimoGuardado = springDataEnvioMaritimoRepository.save(envioMaritimoEntity);

        return new EnvioMaritimo(
                envioMaritimoGuardado.getNumeroGuia(),
                envioMaritimoGuardado.getFechaRegistro(),
                envioMaritimoGuardado.getFechaEntrega(),
                envioMaritimoGuardado.getPrecioEnvio(),
                envioMaritimoGuardado.getNumeroFlota(),
                envioMaritimoGuardado.getCantidadProducto(),
                envioMaritimoGuardado.getCliente().getIdCliente(),
                envioMaritimoGuardado.getProducto().getIdProducto(),
                envioMaritimoGuardado.getPuertoEntrega().getIdPuerto()
        );
    }



    @Override
    public List<EnvioMaritimoDetalle> listarEnviosMaritimos() {
        return springDataEnvioMaritimoRepository.findAll()
                .stream()
                .map(envioMaritimoEntity -> new EnvioMaritimoDetalle(
                        envioMaritimoEntity.getNumeroGuia(),
                        envioMaritimoEntity.getFechaRegistro(),
                        envioMaritimoEntity.getFechaEntrega(),
                        envioMaritimoEntity.getPrecioEnvio(),
                        envioMaritimoEntity.getNumeroFlota(),
                        envioMaritimoEntity.getCantidadProducto(),
                        new Cliente(
                                envioMaritimoEntity.getCliente().getIdCliente(),
                                envioMaritimoEntity.getCliente().getNombre(),
                                null,
                                null,
                                null
                        ),
                        new Producto(
                                envioMaritimoEntity.getProducto().getIdProducto(),
                                envioMaritimoEntity.getProducto().getNombre(),
                                null,
                                envioMaritimoEntity.getProducto().getTipoProducto()
                        ),
                        new Puerto(
                                envioMaritimoEntity.getPuertoEntrega().getIdPuerto(),
                                envioMaritimoEntity.getPuertoEntrega().getNombre(),
                                null
                        )
                )).collect(Collectors.toList());
    }

    @Override
    public EnvioMaritimo modificarEnvioMaritimo(Long numeroGuia, EnvioMaritimo envioMaritimo) {

        EnvioMaritimoEntity envioExistente = springDataEnvioMaritimoRepository.findById(numeroGuia)
                .orElseThrow(() -> new RuntimeException("Envío terrestre no encontrado con número de guía: " + numeroGuia));

        ClienteEntity cliente = springDataClienteRepository.findById(envioMaritimo.cliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        ProductoEntity producto = springDataProductoRepository.findById(envioMaritimo.producto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        PuertoEntity puerto = springDataPuertoRepository.findById(envioMaritimo.puerto())
                .orElseThrow(() -> new RuntimeException("Puerto no encontrada"));

        envioExistente.setFechaRegistro(envioMaritimo.fechaRegistro());
        envioExistente.setFechaEntrega(envioMaritimo.fechaEntrega());
        envioExistente.setPrecioEnvio(envioMaritimo.precioEnvio());
        envioExistente.setNumeroFlota(envioMaritimo.numeroFlota());
        envioExistente.setCantidadProducto(envioMaritimo.cantidadProducto());
        envioExistente.setCliente(cliente);
        envioExistente.setProducto(producto);
        envioExistente.setPuertoEntrega(puerto);

        EnvioMaritimoEntity envioMaritimoEntityActualizado = springDataEnvioMaritimoRepository.save(envioExistente);

        // Retornar al modelo de dominio
        return new EnvioMaritimo(
                envioMaritimoEntityActualizado.getNumeroGuia(),
                envioMaritimoEntityActualizado.getFechaRegistro(),
                envioMaritimoEntityActualizado.getFechaEntrega(),
                envioMaritimoEntityActualizado.getPrecioEnvio(),
                envioMaritimoEntityActualizado.getNumeroFlota(),
                envioMaritimoEntityActualizado.getCantidadProducto(),
                envioMaritimoEntityActualizado.getCliente().getIdCliente(),
                envioMaritimoEntityActualizado.getProducto().getIdProducto(),
                envioMaritimoEntityActualizado.getPuertoEntrega().getIdPuerto()
        );
    }

    @Override
    public EnvioMaritimo eliminarEnvioMaritimo(Long numeroGuia) {
        EnvioMaritimoEntity envioEntity = springDataEnvioMaritimoRepository.findById(numeroGuia)
                .orElseThrow(() -> new RuntimeException("Envío no encontrado con número de guía: " + numeroGuia));

        springDataEnvioMaritimoRepository.deleteById(numeroGuia);

        return new EnvioMaritimo(
                envioEntity.getNumeroGuia(),
                envioEntity.getFechaRegistro(),
                envioEntity.getFechaEntrega(),
                envioEntity.getPrecioEnvio(),
                envioEntity.getNumeroFlota(),
                envioEntity.getCantidadProducto(),
                envioEntity.getCliente().getIdCliente(),
                envioEntity.getProducto().getIdProducto(),
                envioEntity.getPuertoEntrega().getIdPuerto()
        );
    }
}


