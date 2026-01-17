package com.irrigation.irrigation.controller;

import com.irrigation.irrigation.dto.ActionIrrigationDTO;
import com.irrigation.irrigation.service.ActionIrrigationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for ActionIrrigation (Irrigation Action) management
 */
@RestController
@RequestMapping("/api/actions")
// @CrossOrigin(origins = "*")
public class ActionIrrigationController {

    private static final Logger logger = LoggerFactory.getLogger(ActionIrrigationController.class);

    private final ActionIrrigationService actionService;

    public ActionIrrigationController(ActionIrrigationService actionService) {
        this.actionService = actionService;
    }

    @PostMapping
    public ResponseEntity<ActionIrrigationDTO> createAction(@RequestBody ActionIrrigationDTO actionDTO) {
        logger.info("POST /api/actions - Creating new irrigation action");
        ActionIrrigationDTO created = actionService.createAction(actionDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ActionIrrigationDTO>> getAllActions() {
        logger.info("GET /api/actions - Fetching all irrigation actions");
        List<ActionIrrigationDTO> actions = actionService.getAllActions();
        return ResponseEntity.ok(actions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActionIrrigationDTO> getActionById(@PathVariable Long id) {
        logger.info("GET /api/actions/{} - Fetching action by ID", id);
        ActionIrrigationDTO action = actionService.getActionById(id);
        return ResponseEntity.ok(action);
    }

    @GetMapping("/parcelle/{parcelleId}")
    public ResponseEntity<List<ActionIrrigationDTO>> getActionsByParcelle(@PathVariable Long parcelleId) {
        logger.info("GET /api/actions/parcelle/{} - Fetching actions for plot", parcelleId);
        List<ActionIrrigationDTO> actions = actionService.getActionsByParcelle(parcelleId);
        return ResponseEntity.ok(actions);
    }

    @PostMapping("/trigger/{parcelleId}")
    public ResponseEntity<String> triggerManualIrrigation(@PathVariable Long parcelleId) {
        logger.info("POST /api/actions/trigger/{} - Manual irrigation trigger", parcelleId);
        // This endpoint allows manual triggering of irrigation
        // For now, it's a placeholder - could be extended with manual logic
        return ResponseEntity.ok("Manual irrigation trigger endpoint (to be implemented)");
    }
}
