package com.irrigation.irrigation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for MesureDTO from Capteurs service (Feign client response)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MesureDTO {

    private Long id;
    private Long capteurId;
    private Double valeur;
    private String unite;
    private LocalDateTime dateMesure;
}
