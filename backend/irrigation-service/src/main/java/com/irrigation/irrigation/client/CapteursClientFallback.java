package com.irrigation.irrigation.client;

import com.irrigation.irrigation.dto.MesureDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Fallback implementation for Capteurs Client (Circuit Breaker)
 */
@Component
public class CapteursClientFallback implements CapteursClient {

    private static final Logger logger = LoggerFactory.getLogger(CapteursClientFallback.class);

    @Override
    public MesureDTO getLatestMesure(Long capteurId) {
        logger.warn("Fallback triggered for getLatestMesure, capteurId: {}", capteurId);
        // Return a default response when service is unavailable
        return null;
    }
}
