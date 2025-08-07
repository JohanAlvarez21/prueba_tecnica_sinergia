package com.empresa.gestionLogistica.application.port.out;

import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestreDetalle;

import java.util.List;

public interface EnvioTerrestreRepositoryOutPort {
    EnvioTerrestre save(EnvioTerrestre envioTerrestre);
    List<EnvioTerrestreDetalle> listarEnviosTerrestres();
    EnvioTerrestre modificarEnvioTerrestre(Long numeroGuia, EnvioTerrestre envioTerrestre);
    EnvioTerrestre eliminarEnvioTerrestre(Long numeroGuia);
}
