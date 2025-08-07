package com.empresa.gestionLogistica.infrastructure.persistance.repository;

import com.empresa.gestionLogistica.infrastructure.persistance.entity.EnvioTerrestreEntity;
import org.springframework.data.jpa.repository.JpaRepository;

//  <>
public interface SpringDataEnvioTerrestreRepository extends JpaRepository<EnvioTerrestreEntity, Long> {

}
