package com.empresa.gestionLogistica.application.service;

import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.EliminarEnvioTerrestreUseCase;
import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.ListarEnviosTerrestresUseCase;
import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.ModificarEnvioTerrestreUseCase;
import com.empresa.gestionLogistica.application.port.in.envioTerrestreUseCases.RegistrarEnvioTerrestreUseCase;
import com.empresa.gestionLogistica.application.port.out.EnvioTerrestreRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestreDetalle;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnvioTerrestreService implements RegistrarEnvioTerrestreUseCase, ListarEnviosTerrestresUseCase,
        ModificarEnvioTerrestreUseCase, EliminarEnvioTerrestreUseCase {

    private final EnvioTerrestreRepositoryOutPort envioTerrestreRepositoryOutPort;

    public EnvioTerrestreService(EnvioTerrestreRepositoryOutPort envioTerrestreRepositoryOutPort) {
        this.envioTerrestreRepositoryOutPort = envioTerrestreRepositoryOutPort;
    }

    @Override
    public EnvioTerrestre registrarEnvioTerrestre(EnvioTerrestre envioTerrestre) {
        double precioNormal = envioTerrestre.precioEnvio();
        double precioConDescuento;
        EnvioTerrestre envioARegistrar = envioTerrestre;

        if (envioTerrestre.cantidadProducto() > 10) {
            precioConDescuento = precioNormal * 0.95;

            envioARegistrar = new EnvioTerrestre(
                    envioTerrestre.numeroGuia(),
                    envioTerrestre.fechaRegistro(),
                    envioTerrestre.fechaEntrega(),
                    precioConDescuento,
                    envioTerrestre.placaVehiculo(),
                    envioTerrestre.cantidadProducto(),
                    envioTerrestre.cliente(),
                    envioTerrestre.producto(),
                    envioTerrestre.bodega()
            );
        }

        return envioTerrestreRepositoryOutPort.save(envioARegistrar);
    }

    @Override
    public List<EnvioTerrestreDetalle> listarEnviosTerrestres() {
        return envioTerrestreRepositoryOutPort.listarEnviosTerrestres();
    }

    @Override
    public EnvioTerrestre modificarEnvioTerrestre(Long numeroGuia, EnvioTerrestre envioTerrestre) {
        double precioNormal = envioTerrestre.precioEnvio();
        double precioConDescuento = precioNormal;

        if (envioTerrestre.cantidadProducto() > 10) {
            precioConDescuento = precioNormal * 0.95;
        }

        EnvioTerrestre envioModificado = new EnvioTerrestre(
                numeroGuia,
                envioTerrestre.fechaRegistro(),
                envioTerrestre.fechaEntrega(),
                precioConDescuento,
                envioTerrestre.placaVehiculo(),
                envioTerrestre.cantidadProducto(),
                envioTerrestre.cliente(),
                envioTerrestre.producto(),
                envioTerrestre.bodega()
        );

        return envioTerrestreRepositoryOutPort.modificarEnvioTerrestre(numeroGuia, envioModificado);
    }

    @Override
    public EnvioTerrestre eliminarEnvioTerrestre(Long numeroGuia) {
        return envioTerrestreRepositoryOutPort.eliminarEnvioTerrestre(numeroGuia);
    }
}
