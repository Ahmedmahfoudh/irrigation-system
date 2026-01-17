package com.irrigation.irrigation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Parcelle Entity - Represents an irrigation plot
 */
@Entity
@Table(name = "parcelles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Parcelle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private Double superficie;

    @Column(name = "seuil_humidite_min", nullable = false)
    private Double seuilHumiditMin;

    @Column(name = "seuil_humidite_max", nullable = false)
    private Double seuilHumiditMax;

    @Column(name = "capteur_id")
    private Long capteurId;
}
