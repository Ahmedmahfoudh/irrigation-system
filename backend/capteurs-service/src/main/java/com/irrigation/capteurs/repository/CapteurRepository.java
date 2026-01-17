package com.irrigation.capteurs.repository;

import com.irrigation.capteurs.entity.Capteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Capteur entity
 */
@Repository
public interface CapteurRepository extends JpaRepository<Capteur, Long> {

    List<Capteur> findByType(Capteur.TypeCapteur type);

    List<Capteur> findByEtat(Capteur.EtatCapteur etat);

    List<Capteur> findByLocalisation(String localisation);
}
