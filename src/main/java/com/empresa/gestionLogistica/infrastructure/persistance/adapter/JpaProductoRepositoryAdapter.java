package com.empresa.gestionLogistica.infrastructure.persistance.adapter;


import com.empresa.gestionLogistica.application.port.out.ProductoRepositoryOutPort;
import com.empresa.gestionLogistica.domain.model.Producto;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.ProductoEntity;
import com.empresa.gestionLogistica.infrastructure.persistance.repository.SpringDataProductoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class JpaProductoRepositoryAdapter implements ProductoRepositoryOutPort {

    private final SpringDataProductoRepository springDataProductoRepository;

    public JpaProductoRepositoryAdapter(SpringDataProductoRepository springDataProductoRepository) {
        this.springDataProductoRepository = springDataProductoRepository;
    }

    @Override
    public Producto save(Producto producto) {
        ProductoEntity productoEntity = new ProductoEntity(producto.idProducto(), producto.nombre(),
                producto.descripcion(), producto.tipoProducto(), null,null);

        final ProductoEntity productoGuardado = springDataProductoRepository.save(productoEntity);

        return new Producto(productoGuardado.getIdProducto(), productoGuardado.getNombre(), productoGuardado.getDescripcion(),
                productoGuardado.getTipoProducto());
    }

    @Override
    public List<Producto> listarProductos() {
        return springDataProductoRepository.findAll()
                .stream()
                .map(productoEntity -> new Producto(
                        productoEntity.getIdProducto(),
                        productoEntity.getNombre(),
                        productoEntity.getDescripcion(),
                        productoEntity.getTipoProducto()
                )).collect(Collectors.toList());
    }


//    @Override
//    public Optional<Cliente> findClienteById(Long id) {
//        return Optional.empty();
//    }

//    @Override
//    public Optional<Usuario> findUsuarioById(Long id) {
//        final UsuarioEntity usuarioEncontrado = springDataUsuarioRepositorio.findById(id).orElseThrow(
//                ()-> new IllegalArgumentException("Usuario no encontrado")
//        );
//        return Optional.of(new Usuario(usuarioEncontrado.getId(), usuarioEncontrado.getNombre(), usuarioEncontrado.getApellido()));
//    }
}
