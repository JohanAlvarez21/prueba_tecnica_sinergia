package com.empresa.gestionLogistica.application.port.out;

import com.empresa.gestionLogistica.domain.model.Bodega;
import com.empresa.gestionLogistica.domain.model.Cliente;

import java.util.List;

public interface BodegaRepositoryOutPort {
    Bodega save(Bodega bodega);
    List<Bodega> listarBodegas();
}
