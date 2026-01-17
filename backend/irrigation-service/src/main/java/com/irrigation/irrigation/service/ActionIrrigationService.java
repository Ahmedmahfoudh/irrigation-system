package com.irrigation.irrigation.service;

import com.irrigation.irrigation.dto.ActionIrrigationDTO;
import com.irrigation.irrigation.entity.ActionIrrigation;
import com.irrigation.irrigation.exception.ResourceNotFoundException;
import com.irrigation.irrigation.mapper.ActionIrrigationMapper;
import com.irrigation.irrigation.repository.ActionIrrigationRepository;
import com.irrigation.irrigation.repository.ParcelleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing ActionIrrigation (Irrigation Actions)
 */
@Service
@Transactional
public class ActionIrrigationService {

    private static final Logger logger = LoggerFactory.getLogger(ActionIrrigationService.class);

    private final ActionIrrigationRepository actionRepository;
    private final ParcelleRepository parcelleRepository;
    private final ActionIrrigationMapper actionMapper;

    public ActionIrrigationService(ActionIrrigationRepository actionRepository,
            ParcelleRepository parcelleRepository,
            ActionIrrigationMapper actionMapper) {
        this.actionRepository = actionRepository;
        this.parcelleRepository = parcelleRepository;
        this.actionMapper = actionMapper;
    }

    /**
     * Create a new irrigation action
     */
    public ActionIrrigationDTO createAction(ActionIrrigationDTO actionDTO) {
        logger.info("Creating new irrigation action for parcelle ID: {}", actionDTO.getParcelleId());

        // Verify plot exists
        if (!parcelleRepository.existsById(actionDTO.getParcelleId())) {
            throw new ResourceNotFoundException("Parcelle not found with ID: " + actionDTO.getParcelleId());
        }

        ActionIrrigation action = actionMapper.toEntity(actionDTO);
        if (action.getDateDebut() == null) {
            action.setDateDebut(LocalDateTime.now());
        }
        if (action.getStatut() == null) {
            action.setStatut(ActionIrrigation.StatutAction.EN_COURS);
        }

        ActionIrrigation saved = actionRepository.save(action);
        logger.info("Irrigation action created successfully with ID: {}", saved.getId());

        return actionMapper.toDTO(saved);
    }

    /**
     * Get all irrigation actions
     */
    @Transactional(readOnly = true)
    public List<ActionIrrigationDTO> getAllActions() {
        logger.debug("Fetching all irrigation actions");
        return actionRepository.findAll().stream()
                .map(actionMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get irrigation actions by plot
     */
    @Transactional(readOnly = true)
    public List<ActionIrrigationDTO> getActionsByParcelle(Long parcelleId) {
        logger.debug("Fetching irrigation actions for parcelle ID: {}", parcelleId);

        if (!parcelleRepository.existsById(parcelleId)) {
            throw new ResourceNotFoundException("Parcelle not found with ID: " + parcelleId);
        }

        return actionRepository.findByParcelleIdOrderByDateDebutDesc(parcelleId).stream()
                .map(actionMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get irrigation action by ID
     */
    @Transactional(readOnly = true)
    public ActionIrrigationDTO getActionById(Long id) {
        logger.debug("Fetching irrigation action with ID: {}", id);
        ActionIrrigation action = actionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Action not found with ID: " + id));
        return actionMapper.toDTO(action);
    }
}
