package com.irrigation.irrigation.repository;

import com.irrigation.irrigation.entity.Parcelle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for Parcelle entity
 */
@Repository
public interface ParcelleRepository extends JpaRepository<Parcelle, Long> {

    Optional<Parcelle> findByCapteurId(Long capteurId);
}
