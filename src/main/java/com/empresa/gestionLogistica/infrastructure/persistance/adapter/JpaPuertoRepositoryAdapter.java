package com.empresa.gestionLogistica.infrastructure.persistance.adapter;

import com.empresa.gestionLogistica.application.port.out.PuertoRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.Puerto;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.PuertoEntity;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataPuertoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class JpaPuertoRepositoryAdapter implements PuertoRepositoryOutPort {

    private final SpringDataPuertoRepository springDataPuertoRepository;

    public JpaPuertoRepositoryAdapter(SpringDataPuertoRepository springDataPuertoRepository) {
        this.springDataPuertoRepository = springDataPuertoRepository;
    }

    @Override
    public Puerto save(Puerto puerto) {
        PuertoEntity puertoEntity = new PuertoEntity(puerto.idPuerto(), puerto.nombre(), puerto.ubicacion(), null);

        final PuertoEntity puertoGuardado = springDataPuertoRepository.save(puertoEntity);

        return new Puerto(puertoGuardado.getIdPuerto(), puertoGuardado.getNombre(), puertoGuardado.getUbicacion());
    }

    @Override
    public List<Puerto> listarPuertos() {
        return springDataPuertoRepository.findAll()
                .stream()
                .map(puertoEntity -> new Puerto(
                        puertoEntity.getIdPuerto(),
                        puertoEntity.getNombre(),
                        puertoEntity.getUbicacion()
                )).collect(Collectors.toList());
    }
}
