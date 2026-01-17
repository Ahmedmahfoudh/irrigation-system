package com.irrigation.irrigation.service;

import com.irrigation.irrigation.dto.ParcelleDTO;
import com.irrigation.irrigation.entity.Parcelle;
import com.irrigation.irrigation.exception.ResourceNotFoundException;
import com.irrigation.irrigation.mapper.ParcelleMapper;
import com.irrigation.irrigation.repository.ParcelleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing Parcelles (Irrigation Plots)
 */
@Service
@Transactional
public class ParcelleService {

    private static final Logger logger = LoggerFactory.getLogger(ParcelleService.class);

    private final ParcelleRepository parcelleRepository;
    private final ParcelleMapper parcelleMapper;

    public ParcelleService(ParcelleRepository parcelleRepository, ParcelleMapper parcelleMapper) {
        this.parcelleRepository = parcelleRepository;
        this.parcelleMapper = parcelleMapper;
    }

    /**
     * Create a new plot
     */
    public ParcelleDTO createParcelle(ParcelleDTO parcelleDTO) {
        logger.info("Creating new parcelle: {}", parcelleDTO.getNom());

        Parcelle parcelle = parcelleMapper.toEntity(parcelleDTO);
        Parcelle saved = parcelleRepository.save(parcelle);

        logger.info("Parcelle created successfully with ID: {}", saved.getId());
        return parcelleMapper.toDTO(saved);
    }

    /**
     * Get all plots
     */
    @Transactional(readOnly = true)
    public List<ParcelleDTO> getAllParcelles() {
        logger.debug("Fetching all parcelles");
        return parcelleRepository.findAll().stream()
                .map(parcelleMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get plot by ID
     */
    @Transactional(readOnly = true)
    public ParcelleDTO getParcelleById(Long id) {
        logger.debug("Fetching parcelle with ID: {}", id);
        Parcelle parcelle = parcelleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Parcelle not found with ID: " + id));
        return parcelleMapper.toDTO(parcelle);
    }

    /**
     * Update existing plot
     */
    public ParcelleDTO updateParcelle(Long id, ParcelleDTO parcelleDTO) {
        logger.info("Updating parcelle with ID: {}", id);

        Parcelle existing = parcelleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Parcelle not found with ID: " + id));

        parcelleMapper.updateEntityFromDTO(parcelleDTO, existing);
        Parcelle updated = parcelleRepository.save(existing);

        logger.info("Parcelle updated successfully: ID={}", id);
        return parcelleMapper.toDTO(updated);
    }

    /**
     * Delete plot
     */
    public void deleteParcelle(Long id) {
        logger.info("Deleting parcelle with ID: {}", id);

        if (!parcelleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Parcelle not found with ID: " + id);
        }

        parcelleRepository.deleteById(id);
        logger.info("Parcelle deleted successfully: ID={}", id);
    }
}
