package com.empresa.gestionLogistica.infrastructure.persistance.entity;

import com.empresa.gestionLogistica.domain.model.EnvioMaritimo;
import com.empresa.gestionLogistica.domain.model.EnvioTerrestre;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "puertos")
@AllArgsConstructor
@Data
@NoArgsConstructor
public class PuertoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_puerto")
    private Long idPuerto;

    private String nombre;

    private String ubicacion;

    @OneToMany(mappedBy = "puertoEntrega", cascade = CascadeType.ALL)
    private List<EnvioMaritimoEntity> enviosMaritimos;
}
