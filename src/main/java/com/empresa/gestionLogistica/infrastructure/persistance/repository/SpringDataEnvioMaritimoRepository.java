package com.empresa.gestionLogistica.infrastructure.persistance.repository;

import com.empresa.gestionLogistica.infrastructure.persistance.entity.EnvioMaritimoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataEnvioMaritimoRepository extends JpaRepository<EnvioMaritimoEntity, Long> {

}
