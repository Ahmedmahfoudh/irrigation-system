package com.irrigation.irrigation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Event DTO received from Kafka (from Capteurs service)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MesureEventDTO {

    private Long mesureId;
    private Long capteurId;
    private TypeCapteur typeCapteur;
    private String localisation;
    private Double valeur;
    private String unite;
    private LocalDateTime dateMesure;

    public enum TypeCapteur {
        HUMIDITE,
        TEMPERATURE
    }
}
