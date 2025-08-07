package com.empresa.gestionLogistica.infrastructure.persistance.adapter;

import com.empresa.gestionLogistica.application.port.out.BodegaRepositoryOutPort;
import com.empresa.gestionLogistica.application.port.out.EnvioTerrestreRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.*;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.BodegaEntity;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.ClienteEntity;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.EnvioTerrestreEntity;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.ProductoEntity;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataBodegaRepository;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataClienteRepository;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataEnvioTerrestreRepository;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataProductoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class JpaEnvioTerrestreRepositoryAdapter implements EnvioTerrestreRepositoryOutPort {

    private final SpringDataEnvioTerrestreRepository springDataEnvioTerrestreRepository;
    private final SpringDataClienteRepository springDataClienteRepository;
    private final SpringDataProductoRepository springDataProductoRepository;
    private final SpringDataBodegaRepository springDataBodegaRepository;

    public JpaEnvioTerrestreRepositoryAdapter(SpringDataEnvioTerrestreRepository springDataEnvioTerrestreRepository, SpringDataClienteRepository springDataClienteRepository, SpringDataProductoRepository springDataProductoRepository, SpringDataBodegaRepository springDataBodegaRepository) {
        this.springDataEnvioTerrestreRepository = springDataEnvioTerrestreRepository;
        this.springDataClienteRepository = springDataClienteRepository;
        this.springDataProductoRepository = springDataProductoRepository;
        this.springDataBodegaRepository = springDataBodegaRepository;
    }

    @Override
    public EnvioTerrestre save(EnvioTerrestre envioTerrestre) {

        ClienteEntity cliente = springDataClienteRepository.findById(envioTerrestre.cliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        ProductoEntity producto = springDataProductoRepository.findById(envioTerrestre.producto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        BodegaEntity bodega = springDataBodegaRepository.findById(envioTerrestre.bodega())
                .orElseThrow(() -> new RuntimeException("Bodega no encontrada"));

        EnvioTerrestreEntity envioTerrestreEntity = new EnvioTerrestreEntity(
                null,
                envioTerrestre.fechaRegistro(),
                envioTerrestre.fechaEntrega(),
                envioTerrestre.precioEnvio(),
                envioTerrestre.placaVehiculo(),
                envioTerrestre.cantidadProducto(),
                cliente,
                producto,
                bodega
        );

        EnvioTerrestreEntity envioTerrestreGuardado = springDataEnvioTerrestreRepository.save(envioTerrestreEntity);

        return new EnvioTerrestre(
                envioTerrestreGuardado.getNumeroGuia(),
                envioTerrestreGuardado.getFechaRegistro(),
                envioTerrestreGuardado.getFechaEntrega(),
                envioTerrestreGuardado.getPrecioEnvio(),
                envioTerrestreGuardado.getPlacaVehiculo(),
                envioTerrestreGuardado.getCantidadProducto(),
                envioTerrestreGuardado.getCliente().getIdCliente(),
                envioTerrestreGuardado.getProducto().getIdProducto(),
                envioTerrestreGuardado.getBodegaEntrega().getIdBodega()
        );
    }



    @Override
    public List<EnvioTerrestreDetalle> listarEnviosTerrestres() {
        return springDataEnvioTerrestreRepository.findAll()
                .stream()
                .map(envioTerrestreEntity -> new EnvioTerrestreDetalle(
                        envioTerrestreEntity.getNumeroGuia(),
                        envioTerrestreEntity.getFechaRegistro(),
                        envioTerrestreEntity.getFechaEntrega(),
                        envioTerrestreEntity.getPrecioEnvio(),
                        envioTerrestreEntity.getPlacaVehiculo(),
                        envioTerrestreEntity.getCantidadProducto(),
                        new Cliente(
                                envioTerrestreEntity.getCliente().getIdCliente(),
                                envioTerrestreEntity.getCliente().getNombre(),
                                null,
                                null,
                                null
                        ),
                        new Producto(
                                envioTerrestreEntity.getProducto().getIdProducto(),
                                envioTerrestreEntity.getProducto().getNombre(),
                                null,
                                envioTerrestreEntity.getProducto().getTipoProducto()
                        ),
                        new Bodega(
                                envioTerrestreEntity.getBodegaEntrega().getIdBodega(),
                                envioTerrestreEntity.getBodegaEntrega().getNombre(),
                                null
                        )
                )).collect(Collectors.toList());
    }

    @Override
    public EnvioTerrestre modificarEnvioTerrestre(Long numeroGuia, EnvioTerrestre envioTerrestre) {

        EnvioTerrestreEntity envioExistente = springDataEnvioTerrestreRepository.findById(numeroGuia)
                .orElseThrow(() -> new RuntimeException("Envío terrestre no encontrado con número de guía: " + numeroGuia));

        ClienteEntity cliente = springDataClienteRepository.findById(envioTerrestre.cliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        ProductoEntity producto = springDataProductoRepository.findById(envioTerrestre.producto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        BodegaEntity bodega = springDataBodegaRepository.findById(envioTerrestre.bodega())
                .orElseThrow(() -> new RuntimeException("Bodega no encontrada"));

        envioExistente.setFechaRegistro(envioTerrestre.fechaRegistro());
        envioExistente.setFechaEntrega(envioTerrestre.fechaEntrega());
        envioExistente.setPrecioEnvio(envioTerrestre.precioEnvio());
        envioExistente.setPlacaVehiculo(envioTerrestre.placaVehiculo());
        envioExistente.setCantidadProducto(envioTerrestre.cantidadProducto());
        envioExistente.setCliente(cliente);
        envioExistente.setProducto(producto);
        envioExistente.setBodegaEntrega(bodega);

        EnvioTerrestreEntity envioTerrestreEntityActualizado = springDataEnvioTerrestreRepository.save(envioExistente);

        // Retornar al modelo de dominio
        return new EnvioTerrestre(
                envioTerrestreEntityActualizado.getNumeroGuia(),
                envioTerrestreEntityActualizado.getFechaRegistro(),
                envioTerrestreEntityActualizado.getFechaEntrega(),
                envioTerrestreEntityActualizado.getPrecioEnvio(),
                envioTerrestreEntityActualizado.getPlacaVehiculo(),
                envioTerrestreEntityActualizado.getCantidadProducto(),
                envioTerrestreEntityActualizado.getCliente().getIdCliente(),
                envioTerrestreEntityActualizado.getProducto().getIdProducto(),
                envioTerrestreEntityActualizado.getBodegaEntrega().getIdBodega()
        );
    }

    @Override
    public EnvioTerrestre eliminarEnvioTerrestre(Long numeroGuia) {
        EnvioTerrestreEntity envioEntity = springDataEnvioTerrestreRepository.findById(numeroGuia)
                .orElseThrow(() -> new RuntimeException("Envío no encontrado con número de guía: " + numeroGuia));

        springDataEnvioTerrestreRepository.deleteById(numeroGuia);

        return new EnvioTerrestre(
                envioEntity.getNumeroGuia(),
                envioEntity.getFechaRegistro(),
                envioEntity.getFechaEntrega(),
                envioEntity.getPrecioEnvio(),
                envioEntity.getPlacaVehiculo(),
                envioEntity.getCantidadProducto(),
                envioEntity.getCliente().getIdCliente(),
                envioEntity.getProducto().getIdProducto(),
                envioEntity.getBodegaEntrega().getIdBodega()
        );
    }

}


