package com.empresa.gestionLogistica.infrastructure.persistance.repository;

import com.empresa.gestionLogistica.infrastructure.persistance.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

//  <>
public interface SpringDataProductoRepository extends JpaRepository<ProductoEntity, Long> {

}
