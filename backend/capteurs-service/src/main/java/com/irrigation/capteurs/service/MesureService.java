package com.irrigation.capteurs.service;

import com.irrigation.capteurs.dto.MesureDTO;
import com.irrigation.capteurs.dto.MesureEventDTO;
import com.irrigation.capteurs.entity.Capteur;
import com.irrigation.capteurs.entity.Mesure;
import com.irrigation.capteurs.exception.ResourceNotFoundException;
import com.irrigation.capteurs.kafka.MesureProducer;
import com.irrigation.capteurs.mapper.MesureMapper;
import com.irrigation.capteurs.repository.CapteurRepository;
import com.irrigation.capteurs.repository.MesureRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing Mesures (Measurements)
 */
@Service
@Transactional
public class MesureService {

    private static final Logger logger = LoggerFactory.getLogger(MesureService.class);

    private final MesureRepository mesureRepository;
    private final CapteurRepository capteurRepository;
    private final MesureMapper mesureMapper;
    private final MesureProducer mesureProducer;

    public MesureService(MesureRepository mesureRepository,
            CapteurRepository capteurRepository,
            MesureMapper mesureMapper,
            MesureProducer mesureProducer) {
        this.mesureRepository = mesureRepository;
        this.capteurRepository = capteurRepository;
        this.mesureMapper = mesureMapper;
        this.mesureProducer = mesureProducer;
    }

    /**
     * Record a new measurement and publish to Kafka
     */
    public MesureDTO createMesure(MesureDTO mesureDTO) {
        logger.info("Creating new mesure for capteur ID: {}", mesureDTO.getCapteurId());

        // Verify sensor exists
        Capteur capteur = capteurRepository.findById(mesureDTO.getCapteurId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Capteur not found with ID: " + mesureDTO.getCapteurId()));

        // Create and save measurement
        Mesure mesure = mesureMapper.toEntity(mesureDTO);
        if (mesure.getDateMesure() == null) {
            mesure.setDateMesure(LocalDateTime.now());
        }

        Mesure saved = mesureRepository.save(mesure);
        logger.info("Mesure created successfully with ID: {}", saved.getId());

        // Publish event to Kafka
        MesureEventDTO event = new MesureEventDTO(
                saved.getId(),
                capteur.getId(),
                capteur.getType(),
                capteur.getLocalisation(),
                saved.getValeur(),
                saved.getUnite(),
                saved.getDateMesure());
        mesureProducer.publishMesure(event);

        return mesureMapper.toDTO(saved);
    }

    /**
     * Get all measurements for a sensor
     */
    @Transactional(readOnly = true)
    public List<MesureDTO> getMesuresByCapteur(Long capteurId) {
        logger.debug("Fetching mesures for capteur ID: {}", capteurId);

        if (!capteurRepository.existsById(capteurId)) {
            throw new ResourceNotFoundException("Capteur not found with ID: " + capteurId);
        }

        return mesureRepository.findByCapteurIdOrderByDateMesureDesc(capteurId).stream()
                .map(mesureMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get latest measurement for a sensor
     */
    @Transactional(readOnly = true)
    public MesureDTO getLatestMesureByCapteur(Long capteurId) {
        logger.debug("Fetching latest mesure for capteur ID: {}", capteurId);

        if (!capteurRepository.existsById(capteurId)) {
            throw new ResourceNotFoundException("Capteur not found with ID: " + capteurId);
        }

        Mesure mesure = mesureRepository.findLatestByCapteurId(capteurId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No measurements found for capteur ID: " + capteurId));

        return mesureMapper.toDTO(mesure);
    }

    /**
     * Get all measurements
     */
    @Transactional(readOnly = true)
    public List<MesureDTO> getAllMesures() {
        logger.debug("Fetching all mesures");
        return mesureRepository.findAll().stream()
                .map(mesureMapper::toDTO)
                .collect(Collectors.toList());
    }
}
