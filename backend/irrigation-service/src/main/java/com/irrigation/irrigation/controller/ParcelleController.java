package com.irrigation.irrigation.controller;

import com.irrigation.irrigation.dto.ParcelleDTO;
import com.irrigation.irrigation.service.ParcelleService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Parcelle (Plot) management
 */
@RestController
@RequestMapping("/api/parcelles")
// @CrossOrigin(origins = "*")
public class ParcelleController {

    private static final Logger logger = LoggerFactory.getLogger(ParcelleController.class);

    private final ParcelleService parcelleService;

    public ParcelleController(ParcelleService parcelleService) {
        this.parcelleService = parcelleService;
    }

    @PostMapping
    public ResponseEntity<ParcelleDTO> createParcelle(@Valid @RequestBody ParcelleDTO parcelleDTO) {
        logger.info("POST /api/parcelles - Creating new plot");
        ParcelleDTO created = parcelleService.createParcelle(parcelleDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ParcelleDTO>> getAllParcelles() {
        logger.info("GET /api/parcelles - Fetching all plots");
        List<ParcelleDTO> parcelles = parcelleService.getAllParcelles();
        return ResponseEntity.ok(parcelles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParcelleDTO> getParcelleById(@PathVariable Long id) {
        logger.info("GET /api/parcelles/{} - Fetching plot by ID", id);
        ParcelleDTO parcelle = parcelleService.getParcelleById(id);
        return ResponseEntity.ok(parcelle);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParcelleDTO> updateParcelle(
            @PathVariable Long id,
            @Valid @RequestBody ParcelleDTO parcelleDTO) {
        logger.info("PUT /api/parcelles/{} - Updating plot", id);
        ParcelleDTO updated = parcelleService.updateParcelle(id, parcelleDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParcelle(@PathVariable Long id) {
        logger.info("DELETE /api/parcelles/{} - Deleting plot", id);
        parcelleService.deleteParcelle(id);
        return ResponseEntity.noContent().build();
    }
}
