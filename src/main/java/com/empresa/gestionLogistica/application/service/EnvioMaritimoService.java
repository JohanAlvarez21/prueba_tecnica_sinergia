package com.empresa.gestionLogistica.application.service;

import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.EliminarEnvioMaritimoUseCase;
import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.ListarEnviosMaritimosUseCase;
import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.ModificarEnvioMaritimoUseCase;
import com.empresa.gestionLogistica.application.port.in.envioMaritimoUseCases.RegistrarEnvioMaritimoUseCase;
import com.empresa.gestionLogistica.application.port.out.EnvioMaritimoRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;
import com.empresa.gestionLogistica.domain.model.EnvioMaritimoDetalle;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnvioMaritimoService implements RegistrarEnvioMaritimoUseCase, ListarEnviosMaritimosUseCase,
        ModificarEnvioMaritimoUseCase, EliminarEnvioMaritimoUseCase {

    private final EnvioMaritimoRepositoryOutPort envioMaritimoRepositoryOutPort;

    public EnvioMaritimoService(EnvioMaritimoRepositoryOutPort envioMaritimoRepositoryOutPort) {
        this.envioMaritimoRepositoryOutPort = envioMaritimoRepositoryOutPort;
    }

    @Override
    public EnvioMaritimo registrarEnvioMaritimo(EnvioMaritimo envioMaritimo) {
        double precioNormal = envioMaritimo.precioEnvio();
        double precioConDescuento;
        EnvioMaritimo envioARegistrar = envioMaritimo;

        if (envioMaritimo.cantidadProducto() > 10) {
            precioConDescuento = precioNormal * 0.95;

            envioARegistrar = new EnvioMaritimo(
                    envioMaritimo.numeroGuia(),
                    envioMaritimo.fechaRegistro(),
                    envioMaritimo.fechaEntrega(),
                    precioConDescuento,
                    envioMaritimo.numeroFlota(),
                    envioMaritimo.cantidadProducto(),
                    envioMaritimo.cliente(),
                    envioMaritimo.producto(),
                    envioMaritimo.puerto()
            );
        }

        return envioMaritimoRepositoryOutPort.save(envioARegistrar);
    }

    @Override
    public List<EnvioMaritimoDetalle> listarEnviosMaritimos() {
        return envioMaritimoRepositoryOutPort.listarEnviosMaritimos();
    }

    @Override
    public EnvioMaritimo modificarEnvioMaritimo(Long numeroGuia, EnvioMaritimo envioMaritimo) {
        double precioNormal = envioMaritimo.precioEnvio();
        double precioConDescuento = precioNormal;

        if (envioMaritimo.cantidadProducto() > 10) {
            precioConDescuento = precioNormal * 0.95;
        }

        EnvioMaritimo envioModificado = new EnvioMaritimo(
                numeroGuia,
                envioMaritimo.fechaRegistro(),
                envioMaritimo.fechaEntrega(),
                precioConDescuento,
                envioMaritimo.numeroFlota(),
                envioMaritimo.cantidadProducto(),
                envioMaritimo.cliente(),
                envioMaritimo.producto(),
                envioMaritimo.puerto()
        );

        return envioMaritimoRepositoryOutPort.modificarEnvioMaritimo(numeroGuia, envioModificado);
    }

    @Override
    public EnvioMaritimo eliminarEnvioMaritimo(Long numeroGuia) {
        return envioMaritimoRepositoryOutPort.eliminarEnvioMaritimo(numeroGuia);
    }
}
