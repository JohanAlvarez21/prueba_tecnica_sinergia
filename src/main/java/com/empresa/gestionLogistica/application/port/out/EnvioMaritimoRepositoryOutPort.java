package com.empresa.gestionLogistica.application.port.out;

import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;
import com.empresa.gestionLogistica.domain.model.EnvioMaritimoDetalle;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;

import java.util.List;

public interface EnvioMaritimoRepositoryOutPort {
    EnvioMaritimo save(EnvioMaritimo envioMaritimo);
    List<EnvioMaritimoDetalle> listarEnviosMaritimos();
    EnvioMaritimo modificarEnvioMaritimo(Long numeroGuia, EnvioMaritimo envioMaritimo);
    EnvioMaritimo eliminarEnvioMaritimo(Long numeroGuia);
}
