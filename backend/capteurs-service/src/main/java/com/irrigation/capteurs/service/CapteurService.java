package com.irrigation.capteurs.service;

import com.irrigation.capteurs.dto.CapteurDTO;
import com.irrigation.capteurs.entity.Capteur;
import com.irrigation.capteurs.exception.ResourceNotFoundException;
import com.irrigation.capteurs.mapper.CapteurMapper;
import com.irrigation.capteurs.repository.CapteurRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing Capteurs (Sensors)
 */
@Service
@Transactional
public class CapteurService {

    private static final Logger logger = LoggerFactory.getLogger(CapteurService.class);

    private final CapteurRepository capteurRepository;
    private final CapteurMapper capteurMapper;

    public CapteurService(CapteurRepository capteurRepository, CapteurMapper capteurMapper) {
        this.capteurRepository = capteurRepository;
        this.capteurMapper = capteurMapper;
    }

    /**
     * Create a new sensor
     */
    public CapteurDTO createCapteur(CapteurDTO capteurDTO) {
        logger.info("Creating new capteur: type={}, location={}",
                capteurDTO.getType(), capteurDTO.getLocalisation());

        Capteur capteur = capteurMapper.toEntity(capteurDTO);
        if (capteur.getDateInstallation() == null) {
            capteur.setDateInstallation(LocalDateTime.now());
        }

        Capteur saved = capteurRepository.save(capteur);
        logger.info("Capteur created successfully with ID: {}", saved.getId());

        return capteurMapper.toDTO(saved);
    }

    /**
     * Get all sensors
     */
    @Transactional(readOnly = true)
    public List<CapteurDTO> getAllCapteurs() {
        logger.debug("Fetching all capteurs");
        return capteurRepository.findAll().stream()
                .map(capteurMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get sensor by ID
     */
    @Transactional(readOnly = true)
    public CapteurDTO getCapteurById(Long id) {
        logger.debug("Fetching capteur with ID: {}", id);
        Capteur capteur = capteurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Capteur not found with ID: " + id));
        return capteurMapper.toDTO(capteur);
    }

    /**
     * Update existing sensor
     */
    public CapteurDTO updateCapteur(Long id, CapteurDTO capteurDTO) {
        logger.info("Updating capteur with ID: {}", id);

        Capteur existing = capteurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Capteur not found with ID: " + id));

        capteurMapper.updateEntityFromDTO(capteurDTO, existing);
        Capteur updated = capteurRepository.save(existing);

        logger.info("Capteur updated successfully: ID={}", id);
        return capteurMapper.toDTO(updated);
    }

    /**
     * Delete sensor
     */
    public void deleteCapteur(Long id) {
        logger.info("Deleting capteur with ID: {}", id);

        if (!capteurRepository.existsById(id)) {
            throw new ResourceNotFoundException("Capteur not found with ID: " + id);
        }

        capteurRepository.deleteById(id);
        logger.info("Capteur deleted successfully: ID={}", id);
    }

    /**
     * Get sensors by type
     */
    @Transactional(readOnly = true)
    public List<CapteurDTO> getCapteursByType(Capteur.TypeCapteur type) {
        logger.debug("Fetching capteurs by type: {}", type);
        return capteurRepository.findByType(type).stream()
                .map(capteurMapper::toDTO)
                .collect(Collectors.toList());
    }
}
