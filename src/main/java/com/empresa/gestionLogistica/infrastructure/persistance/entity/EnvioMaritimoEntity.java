package com.empresa.gestionLogistica.infrastructure.persistance.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "envios_maritimos")
@AllArgsConstructor
@NoArgsConstructor
public class EnvioMaritimoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "numero_guia")
    private Long numeroGuia;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;

    @Column(name = "precio_envio")
    private double precioEnvio;

    @Column(name = "numero_flota")
    private String numeroFlota;

    @Column(name = "cantidad_producto")
    private int cantidadProducto;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private ClienteEntity cliente;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private ProductoEntity producto;

    @ManyToOne
    @JoinColumn(name = "id_puerto")
    private PuertoEntity puertoEntrega;
}