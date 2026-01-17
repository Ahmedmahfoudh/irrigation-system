package com.irrigation.capteurs.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Capteur Entity - Represents a sensor in the irrigation system
 */
@Entity
@Table(name = "capteurs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Capteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TypeCapteur type;

    @Column(nullable = false)
    private String localisation;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EtatCapteur etat;

    @Column(nullable = false)
    private LocalDateTime dateInstallation;

    /**
     * Type of sensor
     */
    public enum TypeCapteur {
        HUMIDITE,
        TEMPERATURE
    }

    /**
     * Sensor state
     */
    public enum EtatCapteur {
        ACTIF,
        INACTIF,
        EN_PANNE
    }
}
