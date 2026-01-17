package com.irrigation.irrigation.service;

import com.irrigation.irrigation.dto.ActionIrrigationDTO;
import com.irrigation.irrigation.dto.MesureEventDTO;
import com.irrigation.irrigation.entity.ActionIrrigation;
import com.irrigation.irrigation.entity.Parcelle;
import com.irrigation.irrigation.repository.ParcelleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Service for irrigation decision-making based on sensor measurements
 * This is the core business logic that evaluates when to irrigate
 */
@Service
public class IrrigationDecisionService {

    private static final Logger logger = LoggerFactory.getLogger(IrrigationDecisionService.class);

    // Constants for irrigation calculation
    private static final double BASE_DURATION_MINUTES = 30.0;
    private static final double WATER_PER_HECTARE = 1000.0; // liters per hectare

    private final ParcelleRepository parcelleRepository;
    private final ActionIrrigationService actionService;

    public IrrigationDecisionService(ParcelleRepository parcelleRepository,
            ActionIrrigationService actionService) {
        this.parcelleRepository = parcelleRepository;
        this.actionService = actionService;
    }

    /**
     * Evaluate if irrigation is needed based on received measurement
     * Main business logic: IF humidity < threshold THEN trigger irrigation
     */
    public void evaluateIrrigationNeed(MesureEventDTO event) {
        logger.info("Evaluating irrigation need for capteur ID: {}", event.getCapteurId());

        // Find plot associated with this sensor
        Optional<Parcelle> parcelleOpt = parcelleRepository.findByCapteurId(event.getCapteurId());

        if (parcelleOpt.isEmpty()) {
            logger.debug("No parcelle associated with capteur ID: {}", event.getCapteurId());
            return;
        }

        Parcelle parcelle = parcelleOpt.get();
        double humidity = event.getValeur();

        logger.info("Parcelle '{}': humidity={}, threshold min={}",
                parcelle.getNom(), humidity, parcelle.getSeuilHumiditMin());

        // Decision logic: irrigate if humidity is below minimum threshold
        if (humidity < parcelle.getSeuilHumiditMin()) {
            logger.warn("Humidity below threshold! Triggering irrigation for parcelle: {}", parcelle.getNom());
            triggerIrrigation(parcelle, humidity);
        } else {
            logger.info("Humidity within acceptable range. No irrigation needed for parcelle: {}", parcelle.getNom());
        }
    }

    /**
     * Trigger irrigation action for a plot
     * Calculates duration and water volume based on deficit and plot size
     */
    private void triggerIrrigation(Parcelle parcelle, double currentHumidity) {
        // Calculate humidity deficit
        double deficit = parcelle.getSeuilHumiditMin() - currentHumidity;

        // Calculate irrigation duration (proportional to deficit)
        // Base duration + additional time based on deficit percentage
        int duration = (int) (BASE_DURATION_MINUTES * (1 + deficit / 100.0));

        // Calculate water volume based on plot size
        // Superficie is in hectares, water is in liters
        double volumeEau = parcelle.getSuperficie() * WATER_PER_HECTARE * (1 + deficit / 100.0);

        // Create irrigation action
        ActionIrrigationDTO action = new ActionIrrigationDTO();
        action.setParcelleId(parcelle.getId());
        action.setDateDebut(LocalDateTime.now());
        action.setDuree(duration);
        action.setVolumeEau(volumeEau);
        action.setStatut(ActionIrrigation.StatutAction.EN_COURS);
        action.setHumidityValue(currentHumidity);

        actionService.createAction(action);

        logger.info("Irrigation triggered - Parcelle: {}, Duration: {} min, Volume: {} L, Humidity: {}%",
                parcelle.getNom(), duration, volumeEau, currentHumidity);
    }
}
