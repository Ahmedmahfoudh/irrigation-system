package com.irrigation.irrigation.client;

import com.irrigation.irrigation.dto.MesureDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign client for communicating with Capteurs Service
 */
@FeignClient(name = "capteurs-service", fallback = CapteursClientFallback.class)
public interface CapteursClient {

    @GetMapping("/api/mesures/capteur/{capteurId}/latest")
    MesureDTO getLatestMesure(@PathVariable Long capteurId);
}
