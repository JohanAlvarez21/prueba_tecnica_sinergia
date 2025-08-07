package com.empresa.gestionLogistica.infrastructure.persistance.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "productos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Long idProducto;

    private String nombre;

    private String descripcion;

    @Column(name = "tipo_producto")
    private String tipoProducto;

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL)
    private List<EnvioTerrestreEntity> enviosTerrestres;

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL)
    private List<EnvioMaritimoEntity> enviosMaritimos;
}
