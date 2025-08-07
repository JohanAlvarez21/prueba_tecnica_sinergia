package com.empresa.gestionLogistica.application.port.out;

import com.empresa.gestionLogistica.domain.model.Bodega;
import com.empresa.gestionLogistica.domain.model.Puerto;

import java.util.List;

public interface PuertoRepositoryOutPort {
    Puerto save(Puerto puerto);
    List<Puerto> listarPuertos();
}
