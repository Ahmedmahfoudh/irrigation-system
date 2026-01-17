package com.irrigation.capteurs.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Mesure Entity - Represents a measurement taken by a sensor
 */
@Entity
@Table(name = "mesures", indexes = {
        @Index(name = "idx_capteur_id", columnList = "capteur_id"),
        @Index(name = "idx_date_mesure", columnList = "date_mesure")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mesure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "capteur_id", nullable = false)
    private Long capteurId;

    @Column(nullable = false)
    private Double valeur;

    @Column(nullable = false)
    private String unite;

    @Column(name = "date_mesure", nullable = false)
    private LocalDateTime dateMesure;
}
