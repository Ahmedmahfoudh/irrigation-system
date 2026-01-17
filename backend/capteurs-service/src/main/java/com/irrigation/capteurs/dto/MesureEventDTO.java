package com.irrigation.capteurs.dto;

import com.irrigation.capteurs.entity.Capteur;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Event DTO for Kafka messaging
 * Published when a new measurement is recorded
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MesureEventDTO {

    private Long mesureId;
    private Long capteurId;
    private Capteur.TypeCapteur typeCapteur;
    private String localisation;
    private Double valeur;
    private String unite;
    private LocalDateTime dateMesure;
}
