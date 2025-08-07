package com.empresa.gestionLogistica.application.service;

import com.empresa.gestionLogistica.application.port.in.puertoUseCases.ListarPuertosUseCase;
import com.empresa.gestionLogistica.application.port.in.puertoUseCases.RegistrarPuertoUseCase;
import com.empresa.gestionLogistica.application.port.out.PuertoRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.Puerto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PuertoService implements RegistrarPuertoUseCase, ListarPuertosUseCase {

    private final PuertoRepositoryOutPort puertoRepositoryOutPort;

    public PuertoService(PuertoRepositoryOutPort puertoRepositoryOutPort) {
        this.puertoRepositoryOutPort = puertoRepositoryOutPort;
    }

    @Override
    public Puerto registrarPuerto(Puerto puerto) {
        return puertoRepositoryOutPort.save(puerto);
    }

    @Override
    public List<Puerto> listarPuertos() {
        return puertoRepositoryOutPort.listarPuertos();
    }
}
