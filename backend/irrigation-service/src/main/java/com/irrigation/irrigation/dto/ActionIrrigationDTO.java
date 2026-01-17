package com.irrigation.irrigation.dto;

import com.irrigation.irrigation.entity.ActionIrrigation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for ActionIrrigation requests and responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActionIrrigationDTO {

    private Long id;
    private Long parcelleId;
    private LocalDateTime dateDebut;
    private Integer duree;
    private Double volumeEau;
    private ActionIrrigation.StatutAction statut;
    private Double humidityValue;
}
