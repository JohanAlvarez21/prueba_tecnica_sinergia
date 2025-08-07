package com.empresa.gestionLogistica.application.service;

import com.empresa.gestionLogistica.application.port.in.bodegaUseCases.ListarBodegasUseCase;
import com.empresa.gestionLogistica.application.port.in.bodegaUseCases.RegistrarBodegaUseCase;
import com.empresa.gestionLogistica.application.port.out.BodegaRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.Bodega;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BodegaService implements RegistrarBodegaUseCase, ListarBodegasUseCase {

    private final BodegaRepositoryOutPort bodegaRepositoryOutPort;

    public BodegaService(BodegaRepositoryOutPort bodegaRepositoryOutPort) {
        this.bodegaRepositoryOutPort = bodegaRepositoryOutPort;
    }

    @Override
    public Bodega registrarBodega(Bodega bodega) {
        return bodegaRepositoryOutPort.save(bodega);
    }

    @Override
    public List<Bodega> listarBodegas() {
        return bodegaRepositoryOutPort.listarBodegas();
    }
}
