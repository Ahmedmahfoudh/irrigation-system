package com.irrigation.irrigation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * ActionIrrigation Entity - Represents an irrigation action
 */
@Entity
@Table(name = "actions_irrigation", indexes = {
        @Index(name = "idx_parcelle_id", columnList = "parcelle_id"),
        @Index(name = "idx_date_debut", columnList = "date_debut")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActionIrrigation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "parcelle_id", nullable = false)
    private Long parcelleId;

    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;

    @Column(nullable = false)
    private Integer duree; // in minutes

    @Column(name = "volume_eau", nullable = false)
    private Double volumeEau; // in liters

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatutAction statut;

    @Column(name = "humidity_value")
    private Double humidityValue; // Humidity that triggered this action

    public enum StatutAction {
        EN_COURS,
        TERMINEE,
        ANNULEE
    }
}
