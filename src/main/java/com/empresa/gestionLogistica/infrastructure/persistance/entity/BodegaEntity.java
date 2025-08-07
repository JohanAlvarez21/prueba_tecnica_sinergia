package com.empresa.gestionLogistica.infrastructure.persistance.entity;

import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "bodegas")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BodegaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bodega")
    private Long idBodega;

    private String nombre;

    private String ubicacion;

    @OneToMany(mappedBy = "bodegaEntrega", cascade = CascadeType.ALL)
    private List<EnvioTerrestreEntity> envioTerrestre;
}
