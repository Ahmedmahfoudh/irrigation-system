package com.irrigation.capteurs.dto;

import com.irrigation.capteurs.entity.Capteur;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for Capteur requests
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CapteurDTO {

    private Long id;

    @NotNull(message = "Le type de capteur est obligatoire")
    private Capteur.TypeCapteur type;

    @NotBlank(message = "La localisation est obligatoire")
    private String localisation;

    @NotNull(message = "L'état du capteur est obligatoire")
    private Capteur.EtatCapteur etat;

    private LocalDateTime dateInstallation;
}
