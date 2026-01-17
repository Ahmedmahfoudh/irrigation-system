package com.irrigation.capteurs.controller;

import com.irrigation.capteurs.dto.MesureDTO;
import com.irrigation.capteurs.service.MesureService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Mesure (Measurement) management
 */
@RestController
@RequestMapping("/api/mesures")
// @CrossOrigin(origins = "*")
public class MesureController {

    private static final Logger logger = LoggerFactory.getLogger(MesureController.class);

    private final MesureService mesureService;

    public MesureController(MesureService mesureService) {
        this.mesureService = mesureService;
    }

    @PostMapping
    public ResponseEntity<MesureDTO> createMesure(@Valid @RequestBody MesureDTO mesureDTO) {
        logger.info("POST /api/mesures - Recording new measurement");
        MesureDTO created = mesureService.createMesure(mesureDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MesureDTO>> getAllMesures() {
        logger.info("GET /api/mesures - Fetching all measurements");
        List<MesureDTO> mesures = mesureService.getAllMesures();
        return ResponseEntity.ok(mesures);
    }

    @GetMapping("/capteur/{capteurId}")
    public ResponseEntity<List<MesureDTO>> getMesuresByCapteur(@PathVariable Long capteurId) {
        logger.info("GET /api/mesures/capteur/{} - Fetching measurements for sensor", capteurId);
        List<MesureDTO> mesures = mesureService.getMesuresByCapteur(capteurId);
        return ResponseEntity.ok(mesures);
    }

    @GetMapping("/capteur/{capteurId}/latest")
    public ResponseEntity<MesureDTO> getLatestMesureByCapteur(@PathVariable Long capteurId) {
        logger.info("GET /api/mesures/capteur/{}/latest - Fetching latest measurement", capteurId);
        MesureDTO mesure = mesureService.getLatestMesureByCapteur(capteurId);
        return ResponseEntity.ok(mesure);
    }
}
