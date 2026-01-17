package com.irrigation.capteurs.repository;

import com.irrigation.capteurs.entity.Mesure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Mesure entity
 */
@Repository
public interface MesureRepository extends JpaRepository<Mesure, Long> {

    List<Mesure> findByCapteurIdOrderByDateMesureDesc(Long capteurId);

    @Query("SELECT m FROM Mesure m WHERE m.capteurId = :capteurId ORDER BY m.dateMesure DESC LIMIT 1")
    Optional<Mesure> findLatestByCapteurId(Long capteurId);
}
