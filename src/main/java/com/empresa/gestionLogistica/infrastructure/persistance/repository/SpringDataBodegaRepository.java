package com.empresa.gestionLogistica.infrastructure.persistance.repository;

import com.empresa.gestionLogistica.infrastructure.persistance.entity.BodegaEntity;
import com.empresa.gestionLogistica.infrastructure.persistance.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

//  <>
public interface SpringDataBodegaRepository extends JpaRepository<BodegaEntity, Long> {

}
