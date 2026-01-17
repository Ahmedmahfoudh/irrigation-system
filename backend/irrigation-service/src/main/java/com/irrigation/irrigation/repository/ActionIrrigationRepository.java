package com.irrigation.irrigation.repository;

import com.irrigation.irrigation.entity.ActionIrrigation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for ActionIrrigation entity
 */
@Repository
public interface ActionIrrigationRepository extends JpaRepository<ActionIrrigation, Long> {

    List<ActionIrrigation> findByParcelleIdOrderByDateDebutDesc(Long parcelleId);

    List<ActionIrrigation> findByStatutOrderByDateDebutDesc(ActionIrrigation.StatutAction statut);
}
