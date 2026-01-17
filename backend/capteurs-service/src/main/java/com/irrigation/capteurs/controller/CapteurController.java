package com.irrigation.capteurs.controller;

import com.irrigation.capteurs.dto.CapteurDTO;
import com.irrigation.capteurs.service.CapteurService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Capteur (Sensor) management
 */
@RestController
@RequestMapping("/api/capteurs")
// @CrossOrigin(origins = "*")
public class CapteurController {

    private static final Logger logger = LoggerFactory.getLogger(CapteurController.class);

    private final CapteurService capteurService;

    public CapteurController(CapteurService capteurService) {
        this.capteurService = capteurService;
    }

    @PostMapping
    public ResponseEntity<CapteurDTO> createCapteur(@Valid @RequestBody CapteurDTO capteurDTO) {
        logger.info("POST /api/capteurs - Creating new sensor");
        CapteurDTO created = capteurService.createCapteur(capteurDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CapteurDTO>> getAllCapteurs() {
        logger.info("GET /api/capteurs - Fetching all sensors");
        List<CapteurDTO> capteurs = capteurService.getAllCapteurs();
        return ResponseEntity.ok(capteurs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CapteurDTO> getCapteurById(@PathVariable Long id) {
        logger.info("GET /api/capteurs/{} - Fetching sensor by ID", id);
        CapteurDTO capteur = capteurService.getCapteurById(id);
        return ResponseEntity.ok(capteur);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CapteurDTO> updateCapteur(
            @PathVariable Long id,
            @Valid @RequestBody CapteurDTO capteurDTO) {
        logger.info("PUT /api/capteurs/{} - Updating sensor", id);
        CapteurDTO updated = capteurService.updateCapteur(id, capteurDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCapteur(@PathVariable Long id) {
        logger.info("DELETE /api/capteurs/{} - Deleting sensor", id);
        capteurService.deleteCapteur(id);
        return ResponseEntity.noContent().build();
    }
}
