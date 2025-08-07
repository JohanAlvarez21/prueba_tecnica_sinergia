package com.empresa.gestionLogistica.infrastructure.persistance.adapter;

import com.empresa.gestionLogistica.application.port.out.BodegaRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.Bodega;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.BodegaEntity;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataBodegaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class JpaBodegaRepositoryAdapter implements BodegaRepositoryOutPort {

    private final SpringDataBodegaRepository springDataBodegaRepository;

    public JpaBodegaRepositoryAdapter(SpringDataBodegaRepository springDataBodegaRepository) {
        this.springDataBodegaRepository = springDataBodegaRepository;
    }

    @Override
    public Bodega save(Bodega bodega) {
        BodegaEntity bodegaEntity = new BodegaEntity(bodega.idBodega(), bodega.nombre(), bodega.ubicacion(), null);

        final BodegaEntity bodegaGuardada = springDataBodegaRepository.save(bodegaEntity);

        return new Bodega(bodegaGuardada.getIdBodega(), bodegaGuardada.getNombre(), bodegaGuardada.getUbicacion());
    }

    @Override
    public List<Bodega> listarBodegas() {
        return springDataBodegaRepository.findAll()
                .stream()
                .map(bodegaEntity -> new Bodega(
                        bodegaEntity.getIdBodega(),
                        bodegaEntity.getNombre(),
                        bodegaEntity.getUbicacion()
                )).collect(Collectors.toList());
    }
}
