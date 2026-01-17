package com.irrigation.irrigation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for Parcelle requests
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParcelleDTO {

    private Long id;

    @NotBlank(message = "Le nom de la parcelle est obligatoire")
    private String nom;

    @NotNull(message = "La superficie est obligatoire")
    @Positive(message = "La superficie doit être positive")
    private Double superficie;

    @NotNull(message = "Le seuil minimum d'humidité est obligatoire")
    private Double seuilHumiditMin;

    @NotNull(message = "Le seuil maximum d'humidité est obligatoire")
    private Double seuilHumiditMax;

    private Long capteurId;
}
