package com.irrigation.capteurs.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for Mesure requests
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MesureDTO {

    private Long id;

    @NotNull(message = "L'ID du capteur est obligatoire")
    private Long capteurId;

    @NotNull(message = "La valeur de la mesure est obligatoire")
    private Double valeur;

    @NotNull(message = "L'unité est obligatoire")
    private String unite;

    private LocalDateTime dateMesure;
}
